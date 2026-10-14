package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveCapitalCallForecastRequiredCodeRule rule = new AdaptiveCapitalCallForecastRequiredCodeRule("adaptive capital call forecast needs this field");
        AdaptiveCapitalCallForecast item = AdaptiveCapitalCallForecasts.newAdaptiveCapitalCallForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
