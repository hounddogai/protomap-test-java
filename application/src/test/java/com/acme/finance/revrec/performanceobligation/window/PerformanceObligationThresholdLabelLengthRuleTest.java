package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationThresholdLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PerformanceObligationThresholdLabelLengthRule rule = new PerformanceObligationThresholdLabelLengthRule(80);
        PerformanceObligationThreshold item = PerformanceObligationThresholds.newPerformanceObligationThreshold("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
