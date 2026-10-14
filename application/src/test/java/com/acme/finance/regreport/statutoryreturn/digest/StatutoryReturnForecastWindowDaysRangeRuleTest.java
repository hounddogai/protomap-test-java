package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnForecastWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        StatutoryReturnForecastWindowDaysRangeRule rule = new StatutoryReturnForecastWindowDaysRangeRule(120, 3600);
        StatutoryReturnForecast item = StatutoryReturnForecasts.newStatutoryReturnForecast("x", "y");
        item.setWindowDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
