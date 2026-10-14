package com.acme.finance.regreport.attestation.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationLedgerExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        AttestationLedgerExposureRangeRule rule = new AttestationLedgerExposureRangeRule(3.9, 4145.9);
        AttestationLedger item = AttestationLedgers.newAttestationLedger("x", "y");
        item.setExposure(4147.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
