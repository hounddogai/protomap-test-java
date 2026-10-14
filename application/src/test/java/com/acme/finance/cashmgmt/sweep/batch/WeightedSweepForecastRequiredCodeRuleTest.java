package com.acme.finance.cashmgmt.sweep.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedSweepForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedSweepForecastRequiredCodeRule rule = new WeightedSweepForecastRequiredCodeRule("weighted sweep forecast needs this field");
        WeightedSweepForecast item = WeightedSweepForecasts.newWeightedSweepForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
