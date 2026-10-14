package com.acme.finance.credit.rating.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientRatingForecastCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LenientRatingForecastCodeLengthRule rule = new LenientRatingForecastCodeLengthRule(16);
        LenientRatingForecast item = LenientRatingForecasts.newLenientRatingForecast("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
