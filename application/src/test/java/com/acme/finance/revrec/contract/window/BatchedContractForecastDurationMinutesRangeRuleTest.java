package com.acme.finance.revrec.contract.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedContractForecastDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        BatchedContractForecastDurationMinutesRangeRule rule = new BatchedContractForecastDurationMinutesRangeRule(80, 255);
        BatchedContractForecast item = BatchedContractForecasts.newBatchedContractForecast("x", "y");
        item.setDurationMinutes(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
