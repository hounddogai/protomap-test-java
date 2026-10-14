package com.acme.finance.regreport.validation.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationForecastMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        ValidationForecastMarginRangeRule rule = new ValidationForecastMarginRangeRule(9.6, 2448.3);
        ValidationForecast item = ValidationForecasts.newValidationForecast("x", "y");
        item.setMargin(2449.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
