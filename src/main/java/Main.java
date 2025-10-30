import engine.RuleEngine;
import model.Expense;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws Exception {
        List<Expense> expenses = List.of(
                new Expense("1", "Item1", "Food", 250, "restaurant", "ABC Restaurant"),
                new Expense("2", "Item2", "Entertainment", 50, "club", "FunZone"),
                new Expense("3", "Item3", "Travel", 60, "cab", "FastRide")
        );

        RuleEngine engine = new RuleEngine(
                "src/main/resources/rules/global_rules.json",
                "src/main/resources/rules/expense_rules.json"
        );

        Map<String, List<String>> results = engine.evaluateRules(expenses);

        System.out.println("=== RULE EVALUATION RESULTS ===");
        results.forEach((id, failedRules) -> {
            if (failedRules.isEmpty()) {
                System.out.println("Expense " + id + " ✅ passed all rules");
            } else {
                System.out.println("Expense " + id + " ❌ failed rules:");
                failedRules.forEach(r -> System.out.println("   - " + r));
            }
        });
    }
}
