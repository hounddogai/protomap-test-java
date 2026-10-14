package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedAttestationMetricInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        BatchedAttestationMetricInterestRateRangeRule rule = new BatchedAttestationMetricInterestRateRangeRule(3.6, 178.0);
        BatchedAttestationMetric item = BatchedAttestationMetrics.newBatchedAttestationMetric("x", "y");
        item.setInterestRate(179.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
