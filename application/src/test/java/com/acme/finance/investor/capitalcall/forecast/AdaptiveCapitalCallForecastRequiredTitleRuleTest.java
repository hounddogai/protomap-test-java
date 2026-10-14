package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallForecastRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AdaptiveCapitalCallForecastRequiredTitleRule rule = new AdaptiveCapitalCallForecastRequiredTitleRule("adaptive capital call forecast needs a value");
        AdaptiveCapitalCallForecast item = AdaptiveCapitalCallForecasts.newAdaptiveCapitalCallForecast("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
