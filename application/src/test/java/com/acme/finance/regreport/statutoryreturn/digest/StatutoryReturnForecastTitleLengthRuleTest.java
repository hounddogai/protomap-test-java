package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnForecastTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        StatutoryReturnForecastTitleLengthRule rule = new StatutoryReturnForecastTitleLengthRule(32);
        StatutoryReturnForecast item = StatutoryReturnForecasts.newStatutoryReturnForecast("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
