package com.acme.finance.cashmgmt.forecast.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedForecastExceptionRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        BatchedForecastExceptionRequiredNameRule rule = new BatchedForecastExceptionRequiredNameRule("batched forecast exception needs an entry");
        BatchedForecastException item = BatchedForecastExceptions.newBatchedForecastException("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
