package com.acme.finance.credit.rating.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientRatingForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientRatingForecastRequiredCodeRule rule = new LenientRatingForecastRequiredCodeRule("lenient rating forecast needs a value");
        LenientRatingForecast item = LenientRatingForecasts.newLenientRatingForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
