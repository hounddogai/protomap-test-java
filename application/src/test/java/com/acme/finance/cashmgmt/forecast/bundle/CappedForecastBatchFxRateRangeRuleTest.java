package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedForecastBatchFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        CappedForecastBatchFxRateRangeRule rule = new CappedForecastBatchFxRateRangeRule(2.1, 3426.9);
        CappedForecastBatch item = CappedForecastBatches.newCappedForecastBatch("x", "y");
        item.setFxRate(3428.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
