package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPerformanceObligationPlanTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        StrictPerformanceObligationPlanTitleLengthRule rule = new StrictPerformanceObligationPlanTitleLengthRule(32);
        StrictPerformanceObligationPlan item = StrictPerformanceObligationPlans.newStrictPerformanceObligationPlan("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
