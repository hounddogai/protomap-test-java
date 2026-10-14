package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedProvisionForecastRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        BatchedProvisionForecastRequiredLabelRule rule = new BatchedProvisionForecastRequiredLabelRule("batched provision forecast needs an entry");
        BatchedProvisionForecast item = BatchedProvisionForecasts.newBatchedProvisionForecast("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
