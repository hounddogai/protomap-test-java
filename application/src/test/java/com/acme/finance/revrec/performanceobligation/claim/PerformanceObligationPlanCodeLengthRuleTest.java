package com.acme.finance.revrec.performanceobligation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationPlanCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PerformanceObligationPlanCodeLengthRule rule = new PerformanceObligationPlanCodeLengthRule(120);
        PerformanceObligationPlan item = PerformanceObligationPlans.newPerformanceObligationPlan("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
