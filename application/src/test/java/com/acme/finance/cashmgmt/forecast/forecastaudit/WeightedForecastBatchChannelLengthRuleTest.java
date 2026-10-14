package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedForecastBatchChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        WeightedForecastBatchChannelLengthRule rule = new WeightedForecastBatchChannelLengthRule(255);
        WeightedForecastBatch item = WeightedForecastBatches.newWeightedForecastBatch("x", "y");
        item.setChannel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
