package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Rule {
    private String id;
    private String description;
    private String scope;       // GLOBAL or PER_EXPENSE
    private String condition;   // MVEL expression
    private String action;      // optional: action to take if rule fails
}
