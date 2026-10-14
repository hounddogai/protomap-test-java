package com.acme.finance.regreport.statutoryreturn.returnestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictStatutoryReturnForecastTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        StrictStatutoryReturnForecastTitleLengthRule rule = new StrictStatutoryReturnForecastTitleLengthRule(32);
        StrictStatutoryReturnForecast item = StrictStatutoryReturnForecasts.newStrictStatutoryReturnForecast("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
