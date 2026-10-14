package com.acme.finance.taxops.filing.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingForecastCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        FilingForecastCountryLengthRule rule = new FilingForecastCountryLengthRule(1000);
        FilingForecast item = FilingForecasts.newFilingForecast("x", "y");
        item.setCountry("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
