package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedForecastBatchCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        WeightedForecastBatchCreatedAtRangeRule rule = new WeightedForecastBatchCreatedAtRangeRule(64, 120);
        WeightedForecastBatch item = WeightedForecastBatches.newWeightedForecastBatch("x", "y");
        item.setCreatedAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
