package com.acme.finance.cashmgmt.forecast.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedForecastExceptionStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        BatchedForecastExceptionStartsAtRangeRule rule = new BatchedForecastExceptionStartsAtRangeRule(1000, 3600);
        BatchedForecastException item = BatchedForecastExceptions.newBatchedForecastException("x", "y");
        item.setStartsAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
