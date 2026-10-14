package com.acme.finance.fpna.variance.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceForecastEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        VarianceForecastEntityCodeLengthRule rule = new VarianceForecastEntityCodeLengthRule(255);
        VarianceForecast item = VarianceForecasts.newVarianceForecast("x", "y");
        item.setEntityCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
