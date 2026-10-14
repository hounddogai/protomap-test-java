package com.acme.finance.investor.nav.navcheckpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        NavForecastRequiredCodeRule rule = new NavForecastRequiredCodeRule("nav forecast needs a value");
        NavForecast item = NavForecasts.newNavForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
