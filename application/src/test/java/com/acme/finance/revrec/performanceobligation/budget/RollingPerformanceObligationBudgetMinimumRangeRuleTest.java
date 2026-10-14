package com.acme.finance.revrec.performanceobligation.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingPerformanceObligationBudgetMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        RollingPerformanceObligationBudgetMinimumRangeRule rule = new RollingPerformanceObligationBudgetMinimumRangeRule(3.3, 3687.6);
        RollingPerformanceObligationBudget item = RollingPerformanceObligationBudgets.newRollingPerformanceObligationBudget("x", "y");
        item.setMinimum(3689.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
