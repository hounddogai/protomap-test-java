package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationThresholdCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        AttestationThresholdCeilingRangeRule rule = new AttestationThresholdCeilingRangeRule(4.4, 3473.9);
        AttestationThreshold item = AttestationThresholds.newAttestationThreshold("x", "y");
        item.setCeiling(3475.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
