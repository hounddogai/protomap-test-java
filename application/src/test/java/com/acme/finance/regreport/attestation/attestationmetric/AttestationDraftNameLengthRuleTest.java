package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationDraftNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AttestationDraftNameLengthRule rule = new AttestationDraftNameLengthRule(255);
        AttestationDraft item = AttestationDrafts.newAttestationDraft("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
