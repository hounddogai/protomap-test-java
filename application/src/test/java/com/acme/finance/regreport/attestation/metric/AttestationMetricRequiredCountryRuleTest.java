package com.acme.finance.regreport.attestation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationMetricRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        AttestationMetricRequiredCountryRule rule = new AttestationMetricRequiredCountryRule("attestation metric needs a value");
        AttestationMetric item = AttestationMetrics.newAttestationMetric("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
