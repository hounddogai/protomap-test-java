package com.acme.finance.regreport.validation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ValidationForecastRequiredCodeRule rule = new ValidationForecastRequiredCodeRule("validation forecast needs a value");
        ValidationForecast item = ValidationForecasts.newValidationForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
