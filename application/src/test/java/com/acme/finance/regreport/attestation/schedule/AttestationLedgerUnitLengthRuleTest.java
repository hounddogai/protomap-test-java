package com.acme.finance.regreport.attestation.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationLedgerUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        AttestationLedgerUnitLengthRule rule = new AttestationLedgerUnitLengthRule(1000);
        AttestationLedger item = AttestationLedgers.newAttestationLedger("x", "y");
        item.setUnit("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
