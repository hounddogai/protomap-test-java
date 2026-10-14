package com.acme.finance.regreport.statutoryreturn.returnestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictStatutoryReturnForecastDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        StrictStatutoryReturnForecastDiscountRangeRule rule = new StrictStatutoryReturnForecastDiscountRangeRule(5.2, 3187.3);
        StrictStatutoryReturnForecast item = StrictStatutoryReturnForecasts.newStrictStatutoryReturnForecast("x", "y");
        item.setDiscount(3188.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
