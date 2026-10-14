package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedProvisionForecastMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        BatchedProvisionForecastMarginRangeRule rule = new BatchedProvisionForecastMarginRangeRule(7.1, 2635.1);
        BatchedProvisionForecast item = BatchedProvisionForecasts.newBatchedProvisionForecast("x", "y");
        item.setMargin(2636.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
