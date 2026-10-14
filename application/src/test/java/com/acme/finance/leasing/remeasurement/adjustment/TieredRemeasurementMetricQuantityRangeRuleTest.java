package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredRemeasurementMetricQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        TieredRemeasurementMetricQuantityRangeRule rule = new TieredRemeasurementMetricQuantityRangeRule(120, 3600);
        TieredRemeasurementMetric item = TieredRemeasurementMetrics.newTieredRemeasurementMetric("x", "y");
        item.setQuantity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
