package com.acme.finance.taxops.filing.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingForecastCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FilingForecastCodeLengthRule rule = new FilingForecastCodeLengthRule(32);
        FilingForecast item = FilingForecasts.newFilingForecast("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
