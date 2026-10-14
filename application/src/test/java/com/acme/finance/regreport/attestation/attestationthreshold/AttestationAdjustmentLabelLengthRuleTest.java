package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationAdjustmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AttestationAdjustmentLabelLengthRule rule = new AttestationAdjustmentLabelLengthRule(86400);
        AttestationAdjustment item = AttestationAdjustments.newAttestationAdjustment("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
