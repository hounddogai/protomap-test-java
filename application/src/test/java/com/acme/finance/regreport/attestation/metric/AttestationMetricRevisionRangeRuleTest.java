package com.acme.finance.regreport.attestation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationMetricRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        AttestationMetricRevisionRangeRule rule = new AttestationMetricRevisionRangeRule(120, 1000);
        AttestationMetric item = AttestationMetrics.newAttestationMetric("x", "y");
        item.setRevision(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
