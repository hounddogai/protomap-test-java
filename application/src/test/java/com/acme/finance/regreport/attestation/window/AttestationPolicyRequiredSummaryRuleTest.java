package com.acme.finance.regreport.attestation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationPolicyRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        AttestationPolicyRequiredSummaryRule rule = new AttestationPolicyRequiredSummaryRule("attestation policy needs this field");
        AttestationPolicy item = AttestationPolicies.newAttestationPolicy("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
