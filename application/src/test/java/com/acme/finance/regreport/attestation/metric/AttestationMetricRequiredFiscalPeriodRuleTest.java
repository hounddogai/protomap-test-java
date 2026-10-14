package com.acme.finance.regreport.attestation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationMetricRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        AttestationMetricRequiredFiscalPeriodRule rule = new AttestationMetricRequiredFiscalPeriodRule("attestation metric needs an entry");
        AttestationMetric item = AttestationMetrics.newAttestationMetric("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
