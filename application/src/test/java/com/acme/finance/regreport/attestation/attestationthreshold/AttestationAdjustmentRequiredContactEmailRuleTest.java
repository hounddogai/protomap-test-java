package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationAdjustmentRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        AttestationAdjustmentRequiredContactEmailRule rule = new AttestationAdjustmentRequiredContactEmailRule("attestation adjustment needs an entry");
        AttestationAdjustment item = AttestationAdjustments.newAttestationAdjustment("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
