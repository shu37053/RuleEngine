package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Expense {
    private String expenseId;
    private String itemId;
    private String expenseType;
    private double amountInUsd;
    private String sellerType;
    private String sellerName;
}
