package com.acme.finance.fpna.variance.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceForecastRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        VarianceForecastRequiredEntityCodeRule rule = new VarianceForecastRequiredEntityCodeRule("variance forecast needs this field");
        VarianceForecast item = VarianceForecasts.newVarianceForecast("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
