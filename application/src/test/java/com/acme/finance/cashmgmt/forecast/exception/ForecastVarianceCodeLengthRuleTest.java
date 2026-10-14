package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastVarianceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ForecastVarianceCodeLengthRule rule = new ForecastVarianceCodeLengthRule(255);
        ForecastVariance item = ForecastVariances.newForecastVariance("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
