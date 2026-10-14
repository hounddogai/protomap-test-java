package com.acme.finance.regreport.attestation.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationForecastBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        AttestationForecastBookingDateRangeRule rule = new AttestationForecastBookingDateRangeRule(32, 64);
        AttestationForecast item = AttestationForecasts.newAttestationForecast("x", "y");
        item.setBookingDate(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
