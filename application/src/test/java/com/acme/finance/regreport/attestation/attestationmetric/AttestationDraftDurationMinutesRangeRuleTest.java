package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationDraftDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        AttestationDraftDurationMinutesRangeRule rule = new AttestationDraftDurationMinutesRangeRule(1000, 3600);
        AttestationDraft item = AttestationDrafts.newAttestationDraft("x", "y");
        item.setDurationMinutes(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
