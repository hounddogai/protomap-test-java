package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationRecordCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AttestationRecordCodeLengthRule rule = new AttestationRecordCodeLengthRule(120);
        AttestationRecord item = AttestationRecords.newAttestationRecord("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
