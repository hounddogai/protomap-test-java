package com.acme.finance.revrec.performanceobligation.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingPerformanceObligationThresholdBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        RollingPerformanceObligationThresholdBudgetRangeRule rule = new RollingPerformanceObligationThresholdBudgetRangeRule(8.4, 4849.1);
        RollingPerformanceObligationThreshold item = RollingPerformanceObligationThresholds.newRollingPerformanceObligationThreshold("x", "y");
        item.setBudget(4850.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
