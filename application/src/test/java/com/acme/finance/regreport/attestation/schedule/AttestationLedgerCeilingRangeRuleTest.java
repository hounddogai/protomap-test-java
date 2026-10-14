package com.acme.finance.regreport.attestation.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationLedgerCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        AttestationLedgerCeilingRangeRule rule = new AttestationLedgerCeilingRangeRule(9.9, 4101.7);
        AttestationLedger item = AttestationLedgers.newAttestationLedger("x", "y");
        item.setCeiling(4103.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
