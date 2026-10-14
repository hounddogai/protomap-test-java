package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyCapitalCallForecastCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyCapitalCallForecastCodeLengthRule rule = new LegacyCapitalCallForecastCodeLengthRule(32);
        LegacyCapitalCallForecast item = LegacyCapitalCallForecasts.newLegacyCapitalCallForecast("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
