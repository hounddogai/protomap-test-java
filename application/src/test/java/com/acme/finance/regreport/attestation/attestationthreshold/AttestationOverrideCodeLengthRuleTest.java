package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AttestationOverrideCodeLengthRule rule = new AttestationOverrideCodeLengthRule(64);
        AttestationOverride item = AttestationOverrides.newAttestationOverride("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
