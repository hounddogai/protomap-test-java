package com.acme.finance.credit.rating.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalRatingForecastRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        GlobalRatingForecastRequiredUnitRule rule = new GlobalRatingForecastRequiredUnitRule("global rating forecast needs a value");
        GlobalRatingForecast item = GlobalRatingForecasts.newGlobalRatingForecast("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
