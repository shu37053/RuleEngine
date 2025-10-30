package engine;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import model.Expense;
import model.Rule;
import org.mvel2.MVEL;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RuleEngine {
    private final List<Rule> globalRules;
    private final List<Rule> expenseRules;

    public RuleEngine(String globalRulePath, String expenseRulePath) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        this.globalRules = mapper.readValue(new File(globalRulePath), new TypeReference<>() {});
        this.expenseRules = mapper.readValue(new File(expenseRulePath), new TypeReference<>() {});
    }

    public Map<String, List<String>> evaluateRules(List<Expense> expenses) {
        Map<String, List<String>> result = new LinkedHashMap<>();

        List<String> failedGlobalRules = evaluateGlobalRules(expenses);

        for (Expense expense : expenses) {
            List<String> failed = new ArrayList<>(failedGlobalRules);
            failed.addAll(evaluateExpenseRules(expense));
            result.put(expense.getExpenseId(), failed);
        }

        return result;
    }


    private List<String> evaluateGlobalRules(List<Expense> expenses) {
        double totalAmount = expenses.stream().mapToDouble(Expense::getAmountInUsd).sum();

        List<String> failed = new ArrayList<>();
        for (Rule rule : globalRules) {
            Map<String, Object> vars = Map.of("totalAmount", totalAmount);

            boolean passed = (Boolean) MVEL.eval(rule.getCondition(), vars);
            if (!passed) failed.add(rule.getDescription());
        }
        return failed;
    }

    private List<String> evaluateExpenseRules(Expense expense) {
        List<String> failed = new ArrayList<>();
        for (Rule rule : expenseRules) {
            Map<String, Object> vars = Map.of(
                    "sellerType", expense.getSellerType(),
                    "expenseType", expense.getExpenseType(),
                    "amountInUsd", expense.getAmountInUsd(),
                    "itemId", expense.getItemId(),
                    "sellerName", expense.getSellerName()
            );

            boolean passed = (Boolean) MVEL.eval(rule.getCondition(), vars);
            if (!passed) failed.add(rule.getDescription());
        }
        return failed;
    }
}
