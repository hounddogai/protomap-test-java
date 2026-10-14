package com.acme.finance.regreport.filing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingForecastCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FilingForecastCodeLengthRule rule = new FilingForecastCodeLengthRule(120);
        FilingForecast item = FilingForecasts.newFilingForecast("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
