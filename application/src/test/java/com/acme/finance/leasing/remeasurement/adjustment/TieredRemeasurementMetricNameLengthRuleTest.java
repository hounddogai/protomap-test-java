package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredRemeasurementMetricNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TieredRemeasurementMetricNameLengthRule rule = new TieredRemeasurementMetricNameLengthRule(255);
        TieredRemeasurementMetric item = TieredRemeasurementMetrics.newTieredRemeasurementMetric("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
