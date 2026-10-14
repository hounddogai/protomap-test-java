package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastVarianceTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ForecastVarianceTitleLengthRule rule = new ForecastVarianceTitleLengthRule(64);
        ForecastVariance item = ForecastVariances.newForecastVariance("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
