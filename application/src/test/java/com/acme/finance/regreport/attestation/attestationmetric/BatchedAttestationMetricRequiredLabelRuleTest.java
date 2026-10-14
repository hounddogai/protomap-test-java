package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedAttestationMetricRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        BatchedAttestationMetricRequiredLabelRule rule = new BatchedAttestationMetricRequiredLabelRule("batched attestation metric needs this field");
        BatchedAttestationMetric item = BatchedAttestationMetrics.newBatchedAttestationMetric("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
