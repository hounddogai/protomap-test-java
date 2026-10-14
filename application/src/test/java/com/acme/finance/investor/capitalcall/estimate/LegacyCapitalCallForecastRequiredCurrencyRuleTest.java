package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyCapitalCallForecastRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        LegacyCapitalCallForecastRequiredCurrencyRule rule = new LegacyCapitalCallForecastRequiredCurrencyRule("legacy capital call forecast needs this field");
        LegacyCapitalCallForecast item = LegacyCapitalCallForecasts.newLegacyCapitalCallForecast("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
