package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationBatchFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        AttestationBatchFiscalPeriodLengthRule rule = new AttestationBatchFiscalPeriodLengthRule(80);
        AttestationBatch item = AttestationBatches.newAttestationBatch("x", "y");
        item.setFiscalPeriod("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
