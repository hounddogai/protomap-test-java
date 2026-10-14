package com.acme.finance.revrec.performanceobligation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingPerformanceObligationThresholdLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RollingPerformanceObligationThresholdLabelLengthRule rule = new RollingPerformanceObligationThresholdLabelLengthRule(32);
        RollingPerformanceObligationThreshold item = RollingPerformanceObligationThresholds.newRollingPerformanceObligationThreshold("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
