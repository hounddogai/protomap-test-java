package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationThresholdTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        AttestationThresholdTimezoneLengthRule rule = new AttestationThresholdTimezoneLengthRule(16);
        AttestationThreshold item = AttestationThresholds.newAttestationThreshold("x", "y");
        item.setTimezone("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
