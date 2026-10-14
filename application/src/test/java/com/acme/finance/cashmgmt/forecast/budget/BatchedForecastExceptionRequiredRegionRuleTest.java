package com.acme.finance.cashmgmt.forecast.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedForecastExceptionRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        BatchedForecastExceptionRequiredRegionRule rule = new BatchedForecastExceptionRequiredRegionRule("batched forecast exception needs a value");
        BatchedForecastException item = BatchedForecastExceptions.newBatchedForecastException("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
