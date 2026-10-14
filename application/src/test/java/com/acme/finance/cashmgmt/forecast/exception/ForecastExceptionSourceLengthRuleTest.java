package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastExceptionSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        ForecastExceptionSourceLengthRule rule = new ForecastExceptionSourceLengthRule(80);
        ForecastException item = ForecastExceptions.newForecastException("x", "y");
        item.setSource("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
