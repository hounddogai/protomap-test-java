package com.acme.finance.revrec.performanceobligation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationPlanMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        PerformanceObligationPlanMarginRangeRule rule = new PerformanceObligationPlanMarginRangeRule(4.2, 3836.8);
        PerformanceObligationPlan item = PerformanceObligationPlans.newPerformanceObligationPlan("x", "y");
        item.setMargin(3838.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
