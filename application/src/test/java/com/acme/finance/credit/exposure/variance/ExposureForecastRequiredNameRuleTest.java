package com.acme.finance.credit.exposure.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureForecastRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ExposureForecastRequiredNameRule rule = new ExposureForecastRequiredNameRule("exposure forecast needs this field");
        ExposureForecast item = ExposureForecasts.newExposureForecast("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
