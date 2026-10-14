package com.acme.finance.revrec.contract.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedContractForecastRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        BatchedContractForecastRequiredNameRule rule = new BatchedContractForecastRequiredNameRule("batched contract forecast needs this field");
        BatchedContractForecast item = BatchedContractForecasts.newBatchedContractForecast("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
