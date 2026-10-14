package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationRecordRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AttestationRecordRequiredNameRule rule = new AttestationRecordRequiredNameRule("attestation record needs a value");
        AttestationRecord item = AttestationRecords.newAttestationRecord("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
