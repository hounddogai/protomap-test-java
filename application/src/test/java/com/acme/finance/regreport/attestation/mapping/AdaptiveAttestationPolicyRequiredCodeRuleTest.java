package com.acme.finance.regreport.attestation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveAttestationPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveAttestationPolicyRequiredCodeRule rule = new AdaptiveAttestationPolicyRequiredCodeRule("adaptive attestation policy needs a value");
        AdaptiveAttestationPolicy item = AdaptiveAttestationPolicies.newAdaptiveAttestationPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
