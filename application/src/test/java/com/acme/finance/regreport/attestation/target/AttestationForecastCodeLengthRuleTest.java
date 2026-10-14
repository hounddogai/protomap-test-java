package com.acme.finance.regreport.attestation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationForecastCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AttestationForecastCodeLengthRule rule = new AttestationForecastCodeLengthRule(86400);
        AttestationForecast item = AttestationForecasts.newAttestationForecast("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
