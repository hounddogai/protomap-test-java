package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationVarianceRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        AttestationVarianceRequiredLedgerCodeRule rule = new AttestationVarianceRequiredLedgerCodeRule("attestation variance needs a value");
        AttestationVariance item = AttestationVariances.newAttestationVariance("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
