package com.acme.finance.fpna.driver.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualDriverMetricLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ManualDriverMetricLabelLengthRule rule = new ManualDriverMetricLabelLengthRule(120);
        ManualDriverMetric item = ManualDriverMetrics.newManualDriverMetric("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
