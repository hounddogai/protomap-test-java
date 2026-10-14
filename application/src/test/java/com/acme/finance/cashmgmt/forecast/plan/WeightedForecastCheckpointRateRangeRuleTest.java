package com.acme.finance.cashmgmt.forecast.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedForecastCheckpointRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        WeightedForecastCheckpointRateRangeRule rule = new WeightedForecastCheckpointRateRangeRule(4.2, 2457.0);
        WeightedForecastCheckpoint item = WeightedForecastCheckpoints.newWeightedForecastCheckpoint("x", "y");
        item.setRate(2458.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
