package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedProvisionForecastValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        BatchedProvisionForecastValueDateRangeRule rule = new BatchedProvisionForecastValueDateRangeRule(64, 120);
        BatchedProvisionForecast item = BatchedProvisionForecasts.newBatchedProvisionForecast("x", "y");
        item.setValueDate(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
