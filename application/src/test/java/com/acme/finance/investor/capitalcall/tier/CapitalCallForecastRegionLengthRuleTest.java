package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallForecastRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        CapitalCallForecastRegionLengthRule rule = new CapitalCallForecastRegionLengthRule(32);
        CapitalCallForecast item = CapitalCallForecasts.newCapitalCallForecast("x", "y");
        item.setRegion("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
