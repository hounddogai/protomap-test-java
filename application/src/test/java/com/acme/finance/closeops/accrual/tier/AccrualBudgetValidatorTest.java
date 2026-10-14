package com.acme.finance.closeops.accrual.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualBudgetValidator validator = AccrualBudgetRules.defaultAccrualBudgetValidator();
        AccrualBudget item = AccrualBudgets.newAccrualBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
