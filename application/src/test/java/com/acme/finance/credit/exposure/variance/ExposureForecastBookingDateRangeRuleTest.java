package com.acme.finance.credit.exposure.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureForecastBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        ExposureForecastBookingDateRangeRule rule = new ExposureForecastBookingDateRangeRule(64, 64);
        ExposureForecast item = ExposureForecasts.newExposureForecast("x", "y");
        item.setBookingDate(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
