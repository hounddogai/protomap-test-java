package com.acme.finance.credit.rating.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalRatingForecastRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        GlobalRatingForecastRegionLengthRule rule = new GlobalRatingForecastRegionLengthRule(80);
        GlobalRatingForecast item = GlobalRatingForecasts.newGlobalRatingForecast("x", "y");
        item.setRegion("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
