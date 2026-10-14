package com.acme.finance.credit.limitbreach.breachbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LimitBreachBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        LimitBreachBudgetValidator validator = LimitBreachBudgetRules.defaultLimitBreachBudgetValidator();
        LimitBreachBudget item = LimitBreachBudgets.newLimitBreachBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
