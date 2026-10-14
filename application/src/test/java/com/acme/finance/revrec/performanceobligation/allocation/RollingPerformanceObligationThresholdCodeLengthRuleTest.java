package com.acme.finance.revrec.performanceobligation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingPerformanceObligationThresholdCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RollingPerformanceObligationThresholdCodeLengthRule rule = new RollingPerformanceObligationThresholdCodeLengthRule(255);
        RollingPerformanceObligationThreshold item = RollingPerformanceObligationThresholds.newRollingPerformanceObligationThreshold("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
