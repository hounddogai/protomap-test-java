package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredRemeasurementMetricRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TieredRemeasurementMetricRequiredNameRule rule = new TieredRemeasurementMetricRequiredNameRule("tiered remeasurement metric needs an entry");
        TieredRemeasurementMetric item = TieredRemeasurementMetrics.newTieredRemeasurementMetric("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
