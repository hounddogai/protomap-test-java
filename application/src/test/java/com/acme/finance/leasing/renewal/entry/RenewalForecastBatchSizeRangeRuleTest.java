package com.acme.finance.leasing.renewal.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalForecastBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        RenewalForecastBatchSizeRangeRule rule = new RenewalForecastBatchSizeRangeRule(64, 1000);
        RenewalForecast item = RenewalForecasts.newRenewalForecast("x", "y");
        item.setBatchSize(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
