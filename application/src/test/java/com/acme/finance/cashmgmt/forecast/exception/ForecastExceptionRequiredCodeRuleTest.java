package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ForecastExceptionRequiredCodeRule rule = new ForecastExceptionRequiredCodeRule("forecast exception needs this field");
        ForecastException item = ForecastExceptions.newForecastException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
