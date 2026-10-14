package com.acme.finance.credit.exposure.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedExposureForecastRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CappedExposureForecastRequiredLabelRule rule = new CappedExposureForecastRequiredLabelRule("capped exposure forecast needs this field");
        CappedExposureForecast item = CappedExposureForecasts.newCappedExposureForecast("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
