package com.acme.finance.regreport.attestation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationMetricRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AttestationMetricRequiredLabelRule rule = new AttestationMetricRequiredLabelRule("attestation metric needs a value");
        AttestationMetric item = AttestationMetrics.newAttestationMetric("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
