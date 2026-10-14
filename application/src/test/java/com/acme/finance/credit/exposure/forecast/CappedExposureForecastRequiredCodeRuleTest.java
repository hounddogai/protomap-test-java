package com.acme.finance.credit.exposure.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedExposureForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedExposureForecastRequiredCodeRule rule = new CappedExposureForecastRequiredCodeRule("capped exposure forecast needs an entry");
        CappedExposureForecast item = CappedExposureForecasts.newCappedExposureForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
