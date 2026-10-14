package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPerformanceObligationPlanCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StrictPerformanceObligationPlanCodeLengthRule rule = new StrictPerformanceObligationPlanCodeLengthRule(86400);
        StrictPerformanceObligationPlan item = StrictPerformanceObligationPlans.newStrictPerformanceObligationPlan("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
