package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallForecastChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        AdaptiveCapitalCallForecastChecksumLengthRule rule = new AdaptiveCapitalCallForecastChecksumLengthRule(32);
        AdaptiveCapitalCallForecast item = AdaptiveCapitalCallForecasts.newAdaptiveCapitalCallForecast("x", "y");
        item.setChecksum("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
