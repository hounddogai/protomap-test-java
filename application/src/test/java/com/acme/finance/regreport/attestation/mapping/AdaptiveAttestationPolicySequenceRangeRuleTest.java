package com.acme.finance.regreport.attestation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveAttestationPolicySequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        AdaptiveAttestationPolicySequenceRangeRule rule = new AdaptiveAttestationPolicySequenceRangeRule(32, 32);
        AdaptiveAttestationPolicy item = AdaptiveAttestationPolicies.newAdaptiveAttestationPolicy("x", "y");
        item.setSequence(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
