package com.acme.finance.cashmgmt.sweep.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedSweepForecastExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        WeightedSweepForecastExpiresAtRangeRule rule = new WeightedSweepForecastExpiresAtRangeRule(255, 255);
        WeightedSweepForecast item = WeightedSweepForecasts.newWeightedSweepForecast("x", "y");
        item.setExpiresAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
