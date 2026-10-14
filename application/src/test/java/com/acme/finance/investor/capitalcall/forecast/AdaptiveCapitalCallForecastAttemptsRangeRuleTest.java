package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallForecastAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        AdaptiveCapitalCallForecastAttemptsRangeRule rule = new AdaptiveCapitalCallForecastAttemptsRangeRule(80, 1000);
        AdaptiveCapitalCallForecast item = AdaptiveCapitalCallForecasts.newAdaptiveCapitalCallForecast("x", "y");
        item.setAttempts(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
