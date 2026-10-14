package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationThresholdCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PerformanceObligationThresholdCodeLengthRule rule = new PerformanceObligationThresholdCodeLengthRule(32);
        PerformanceObligationThreshold item = PerformanceObligationThresholds.newPerformanceObligationThreshold("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
