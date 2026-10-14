package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedAttestationMetricFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        BatchedAttestationMetricFiscalPeriodLengthRule rule = new BatchedAttestationMetricFiscalPeriodLengthRule(255);
        BatchedAttestationMetric item = BatchedAttestationMetrics.newBatchedAttestationMetric("x", "y");
        item.setFiscalPeriod("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
