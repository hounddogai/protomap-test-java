package com.acme.finance.revrec.performanceobligation.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationAdjustmentBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        PerformanceObligationAdjustmentBudgetRangeRule rule = new PerformanceObligationAdjustmentBudgetRangeRule(9.5, 2701.8);
        PerformanceObligationAdjustment item = PerformanceObligationAdjustments.newPerformanceObligationAdjustment("x", "y");
        item.setBudget(2703.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
