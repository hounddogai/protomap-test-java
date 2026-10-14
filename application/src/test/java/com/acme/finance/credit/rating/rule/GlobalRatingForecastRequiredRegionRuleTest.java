package com.acme.finance.credit.rating.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalRatingForecastRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        GlobalRatingForecastRequiredRegionRule rule = new GlobalRatingForecastRequiredRegionRule("global rating forecast needs this field");
        GlobalRatingForecast item = GlobalRatingForecasts.newGlobalRatingForecast("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
