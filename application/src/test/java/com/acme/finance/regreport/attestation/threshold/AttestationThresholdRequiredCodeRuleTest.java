package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AttestationThresholdRequiredCodeRule rule = new AttestationThresholdRequiredCodeRule("attestation threshold needs an entry");
        AttestationThreshold item = AttestationThresholds.newAttestationThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
