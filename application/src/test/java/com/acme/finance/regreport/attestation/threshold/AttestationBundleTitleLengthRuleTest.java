package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationBundleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AttestationBundleTitleLengthRule rule = new AttestationBundleTitleLengthRule(86400);
        AttestationBundle item = AttestationBundles.newAttestationBundle("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
