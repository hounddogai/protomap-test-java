package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastExceptionCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ForecastExceptionCodeLengthRule rule = new ForecastExceptionCodeLengthRule(86400);
        ForecastException item = ForecastExceptions.newForecastException("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
