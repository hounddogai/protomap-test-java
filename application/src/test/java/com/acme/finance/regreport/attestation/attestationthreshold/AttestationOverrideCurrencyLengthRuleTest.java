package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationOverrideCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        AttestationOverrideCurrencyLengthRule rule = new AttestationOverrideCurrencyLengthRule(255);
        AttestationOverride item = AttestationOverrides.newAttestationOverride("x", "y");
        item.setCurrency("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
