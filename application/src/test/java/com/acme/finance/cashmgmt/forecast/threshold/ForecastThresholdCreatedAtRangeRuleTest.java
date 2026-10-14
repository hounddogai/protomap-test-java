package com.acme.finance.cashmgmt.forecast.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastThresholdCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        ForecastThresholdCreatedAtRangeRule rule = new ForecastThresholdCreatedAtRangeRule(1000, 3600);
        ForecastThreshold item = ForecastThresholds.newForecastThreshold("x", "y");
        item.setCreatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
