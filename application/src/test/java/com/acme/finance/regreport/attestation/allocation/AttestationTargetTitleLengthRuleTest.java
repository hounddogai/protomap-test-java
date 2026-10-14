package com.acme.finance.regreport.attestation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationTargetTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AttestationTargetTitleLengthRule rule = new AttestationTargetTitleLengthRule(32);
        AttestationTarget item = AttestationTargets.newAttestationTarget("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
