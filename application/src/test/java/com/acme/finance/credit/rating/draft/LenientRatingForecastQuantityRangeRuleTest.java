package com.acme.finance.credit.rating.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientRatingForecastQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        LenientRatingForecastQuantityRangeRule rule = new LenientRatingForecastQuantityRangeRule(32, 120);
        LenientRatingForecast item = LenientRatingForecasts.newLenientRatingForecast("x", "y");
        item.setQuantity(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
