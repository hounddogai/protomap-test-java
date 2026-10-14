package com.acme.finance.investor.nav.navcheckpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavForecastWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        NavForecastWindowDaysRangeRule rule = new NavForecastWindowDaysRangeRule(32, 3600);
        NavForecast item = NavForecasts.newNavForecast("x", "y");
        item.setWindowDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
