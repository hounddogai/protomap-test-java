package com.acme.finance.closeops.periodclose.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseForecastCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PeriodCloseForecastCodeLengthRule rule = new PeriodCloseForecastCodeLengthRule(80);
        PeriodCloseForecast item = PeriodCloseForecasts.newPeriodCloseForecast("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
