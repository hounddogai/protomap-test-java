package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedForecastBatchLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        CappedForecastBatchLimitRangeRule rule = new CappedForecastBatchLimitRangeRule(32, 80);
        CappedForecastBatch item = CappedForecastBatches.newCappedForecastBatch("x", "y");
        item.setLimit(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
