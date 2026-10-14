package com.acme.finance.revrec.performanceobligation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationPlanLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PerformanceObligationPlanLabelLengthRule rule = new PerformanceObligationPlanLabelLengthRule(1000);
        PerformanceObligationPlan item = PerformanceObligationPlans.newPerformanceObligationPlan("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
