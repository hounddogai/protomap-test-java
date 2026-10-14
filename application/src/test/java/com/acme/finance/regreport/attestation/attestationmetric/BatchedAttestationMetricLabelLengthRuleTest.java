package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedAttestationMetricLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        BatchedAttestationMetricLabelLengthRule rule = new BatchedAttestationMetricLabelLengthRule(255);
        BatchedAttestationMetric item = BatchedAttestationMetrics.newBatchedAttestationMetric("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
