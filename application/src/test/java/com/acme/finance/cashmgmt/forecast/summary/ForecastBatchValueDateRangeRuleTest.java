package com.acme.finance.cashmgmt.forecast.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastBatchValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        ForecastBatchValueDateRangeRule rule = new ForecastBatchValueDateRangeRule(1000, 1000);
        ForecastBatch item = ForecastBatches.newForecastBatch("x", "y");
        item.setValueDate(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
