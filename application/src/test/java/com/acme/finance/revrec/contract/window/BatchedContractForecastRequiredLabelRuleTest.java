package com.acme.finance.revrec.contract.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedContractForecastRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        BatchedContractForecastRequiredLabelRule rule = new BatchedContractForecastRequiredLabelRule("batched contract forecast needs an entry");
        BatchedContractForecast item = BatchedContractForecasts.newBatchedContractForecast("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
