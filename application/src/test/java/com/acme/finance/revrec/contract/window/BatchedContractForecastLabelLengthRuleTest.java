package com.acme.finance.revrec.contract.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedContractForecastLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        BatchedContractForecastLabelLengthRule rule = new BatchedContractForecastLabelLengthRule(1000);
        BatchedContractForecast item = BatchedContractForecasts.newBatchedContractForecast("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
