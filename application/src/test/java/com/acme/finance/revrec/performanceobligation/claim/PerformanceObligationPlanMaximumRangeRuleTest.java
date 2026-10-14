package com.acme.finance.revrec.performanceobligation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationPlanMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        PerformanceObligationPlanMaximumRangeRule rule = new PerformanceObligationPlanMaximumRangeRule(0.3, 2053.7);
        PerformanceObligationPlan item = PerformanceObligationPlans.newPerformanceObligationPlan("x", "y");
        item.setMaximum(2055.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
