package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationRecordInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        AttestationRecordInvoiceRefLengthRule rule = new AttestationRecordInvoiceRefLengthRule(120);
        AttestationRecord item = AttestationRecords.newAttestationRecord("x", "y");
        item.setInvoiceRef("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
