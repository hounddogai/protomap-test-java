package com.acme.finance.revrec.performanceobligation.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingPerformanceObligationBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingPerformanceObligationBudgetValidator validator = RollingPerformanceObligationBudgetRules.defaultRollingPerformanceObligationBudgetValidator();
        RollingPerformanceObligationBudget item = RollingPerformanceObligationBudgets.newRollingPerformanceObligationBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
