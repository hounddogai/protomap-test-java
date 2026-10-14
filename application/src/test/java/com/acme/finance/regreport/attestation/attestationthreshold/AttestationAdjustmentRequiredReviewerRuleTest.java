package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationAdjustmentRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        AttestationAdjustmentRequiredReviewerRule rule = new AttestationAdjustmentRequiredReviewerRule("attestation adjustment needs an entry");
        AttestationAdjustment item = AttestationAdjustments.newAttestationAdjustment("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
