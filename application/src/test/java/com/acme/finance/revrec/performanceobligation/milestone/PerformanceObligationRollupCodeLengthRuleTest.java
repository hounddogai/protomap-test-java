package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationRollupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PerformanceObligationRollupCodeLengthRule rule = new PerformanceObligationRollupCodeLengthRule(120);
        PerformanceObligationRollup item = PerformanceObligationRollups.newPerformanceObligationRollup("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
