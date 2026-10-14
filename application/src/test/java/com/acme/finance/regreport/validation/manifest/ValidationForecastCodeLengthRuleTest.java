package com.acme.finance.regreport.validation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationForecastCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ValidationForecastCodeLengthRule rule = new ValidationForecastCodeLengthRule(255);
        ValidationForecast item = ValidationForecasts.newValidationForecast("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
