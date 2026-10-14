package com.acme.finance.credit.rating.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingForecastRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        RatingForecastRequiredFiscalPeriodRule rule = new RatingForecastRequiredFiscalPeriodRule("rating forecast needs an entry");
        RatingForecast item = RatingForecasts.newRatingForecast("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
