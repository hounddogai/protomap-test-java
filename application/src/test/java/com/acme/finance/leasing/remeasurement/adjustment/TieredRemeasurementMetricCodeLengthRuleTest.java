package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredRemeasurementMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TieredRemeasurementMetricCodeLengthRule rule = new TieredRemeasurementMetricCodeLengthRule(16);
        TieredRemeasurementMetric item = TieredRemeasurementMetrics.newTieredRemeasurementMetric("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
