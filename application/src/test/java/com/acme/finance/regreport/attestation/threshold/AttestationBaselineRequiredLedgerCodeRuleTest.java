package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationBaselineRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        AttestationBaselineRequiredLedgerCodeRule rule = new AttestationBaselineRequiredLedgerCodeRule("attestation baseline needs an entry");
        AttestationBaseline item = AttestationBaselines.newAttestationBaseline("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
