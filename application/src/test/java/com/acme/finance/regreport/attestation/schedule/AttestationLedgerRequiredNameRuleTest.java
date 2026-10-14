package com.acme.finance.regreport.attestation.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationLedgerRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AttestationLedgerRequiredNameRule rule = new AttestationLedgerRequiredNameRule("attestation ledger needs an entry");
        AttestationLedger item = AttestationLedgers.newAttestationLedger("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
