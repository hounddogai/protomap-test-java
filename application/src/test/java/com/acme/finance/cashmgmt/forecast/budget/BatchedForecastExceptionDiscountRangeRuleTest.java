package com.acme.finance.cashmgmt.forecast.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedForecastExceptionDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        BatchedForecastExceptionDiscountRangeRule rule = new BatchedForecastExceptionDiscountRangeRule(1.1, 3493.6);
        BatchedForecastException item = BatchedForecastExceptions.newBatchedForecastException("x", "y");
        item.setDiscount(3495.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
