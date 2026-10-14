package com.acme.finance.regreport.validation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationForecastRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ValidationForecastRequiredNameRule rule = new ValidationForecastRequiredNameRule("validation forecast needs an entry");
        ValidationForecast item = ValidationForecasts.newValidationForecast("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
