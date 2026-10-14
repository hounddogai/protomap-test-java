package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedProvisionForecastCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedProvisionForecastCodeLengthRule rule = new BatchedProvisionForecastCodeLengthRule(1000);
        BatchedProvisionForecast item = BatchedProvisionForecasts.newBatchedProvisionForecast("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
