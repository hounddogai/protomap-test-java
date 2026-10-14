package com.acme.finance.credit.rating.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RatingForecastRequiredCodeRule rule = new RatingForecastRequiredCodeRule("rating forecast needs a value");
        RatingForecast item = RatingForecasts.newRatingForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
