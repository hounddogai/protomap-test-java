package com.acme.finance.cashmgmt.forecast.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedForecastExceptionChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        BatchedForecastExceptionChecksumLengthRule rule = new BatchedForecastExceptionChecksumLengthRule(120);
        BatchedForecastException item = BatchedForecastExceptions.newBatchedForecastException("x", "y");
        item.setChecksum("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
