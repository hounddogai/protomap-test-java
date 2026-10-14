package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationAdjustmentContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        AttestationAdjustmentContactEmailLengthRule rule = new AttestationAdjustmentContactEmailLengthRule(3600);
        AttestationAdjustment item = AttestationAdjustments.newAttestationAdjustment("x", "y");
        item.setContactEmail("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
