package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallForecastGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        AdaptiveCapitalCallForecastGraceDaysRangeRule rule = new AdaptiveCapitalCallForecastGraceDaysRangeRule(255, 255);
        AdaptiveCapitalCallForecast item = AdaptiveCapitalCallForecasts.newAdaptiveCapitalCallForecast("x", "y");
        item.setGraceDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
