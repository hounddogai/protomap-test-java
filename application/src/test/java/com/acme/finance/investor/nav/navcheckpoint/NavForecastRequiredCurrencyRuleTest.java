package com.acme.finance.investor.nav.navcheckpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavForecastRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        NavForecastRequiredCurrencyRule rule = new NavForecastRequiredCurrencyRule("nav forecast needs a value");
        NavForecast item = NavForecasts.newNavForecast("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
