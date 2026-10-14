package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastVarianceFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        ForecastVarianceFiscalPeriodLengthRule rule = new ForecastVarianceFiscalPeriodLengthRule(1000);
        ForecastVariance item = ForecastVariances.newForecastVariance("x", "y");
        item.setFiscalPeriod("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
