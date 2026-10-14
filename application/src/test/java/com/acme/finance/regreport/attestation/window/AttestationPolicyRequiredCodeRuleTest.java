package com.acme.finance.regreport.attestation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AttestationPolicyRequiredCodeRule rule = new AttestationPolicyRequiredCodeRule("attestation policy needs an entry");
        AttestationPolicy item = AttestationPolicies.newAttestationPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
