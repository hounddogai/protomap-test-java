package com.acme.finance.cashmgmt.sweep.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedSweepForecastLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        WeightedSweepForecastLabelLengthRule rule = new WeightedSweepForecastLabelLengthRule(3600);
        WeightedSweepForecast item = WeightedSweepForecasts.newWeightedSweepForecast("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
