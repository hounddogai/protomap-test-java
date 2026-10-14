package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationThresholdRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PerformanceObligationThresholdRequiredLabelRule rule = new PerformanceObligationThresholdRequiredLabelRule("performance obligation threshold needs an entry");
        PerformanceObligationThreshold item = PerformanceObligationThresholds.newPerformanceObligationThreshold("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
