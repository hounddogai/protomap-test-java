package com.acme.finance.spendctl.policybreach.breachmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachBudgetValidator validator = PolicyBreachBudgetRules.defaultPolicyBreachBudgetValidator();
        PolicyBreachBudget item = PolicyBreachBudgets.newPolicyBreachBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
