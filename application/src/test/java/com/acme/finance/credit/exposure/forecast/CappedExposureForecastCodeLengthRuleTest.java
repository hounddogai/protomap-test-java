package com.acme.finance.credit.exposure.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedExposureForecastCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CappedExposureForecastCodeLengthRule rule = new CappedExposureForecastCodeLengthRule(86400);
        CappedExposureForecast item = CappedExposureForecasts.newCappedExposureForecast("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
