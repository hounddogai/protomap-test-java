package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationVariancePhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        AttestationVariancePhoneLengthRule rule = new AttestationVariancePhoneLengthRule(86400);
        AttestationVariance item = AttestationVariances.newAttestationVariance("x", "y");
        item.setPhone("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
