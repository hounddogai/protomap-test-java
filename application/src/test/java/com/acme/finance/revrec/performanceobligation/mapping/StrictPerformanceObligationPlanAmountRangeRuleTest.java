package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPerformanceObligationPlanAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        StrictPerformanceObligationPlanAmountRangeRule rule = new StrictPerformanceObligationPlanAmountRangeRule(2.6, 3089.2);
        StrictPerformanceObligationPlan item = StrictPerformanceObligationPlans.newStrictPerformanceObligationPlan("x", "y");
        item.setAmount(3090.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
