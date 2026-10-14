package com.acme.finance.regreport.attestation.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationLedgerRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AttestationLedgerRequiredCodeRule rule = new AttestationLedgerRequiredCodeRule("attestation ledger needs an entry");
        AttestationLedger item = AttestationLedgers.newAttestationLedger("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
