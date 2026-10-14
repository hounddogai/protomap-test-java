package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationDraftRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AttestationDraftRequiredNameRule rule = new AttestationDraftRequiredNameRule("attestation draft needs this field");
        AttestationDraft item = AttestationDrafts.newAttestationDraft("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
