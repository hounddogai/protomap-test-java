package com.acme.finance.cashmgmt.sweep.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedSweepForecastWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        WeightedSweepForecastWeightRangeRule rule = new WeightedSweepForecastWeightRangeRule(0.9, 1614.5);
        WeightedSweepForecast item = WeightedSweepForecasts.newWeightedSweepForecast("x", "y");
        item.setWeight(1616.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
