package com.acme.finance.regreport.attestation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationForecastNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AttestationForecastNameLengthRule rule = new AttestationForecastNameLengthRule(255);
        AttestationForecast item = AttestationForecasts.newAttestationForecast("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
