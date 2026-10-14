package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedForecastBatchRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        WeightedForecastBatchRequiredChannelRule rule = new WeightedForecastBatchRequiredChannelRule("weighted forecast batch needs an entry");
        WeightedForecastBatch item = WeightedForecastBatches.newWeightedForecastBatch("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
