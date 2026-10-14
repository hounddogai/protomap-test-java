package com.acme.finance.regreport.attestation.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationGroupTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AttestationGroupTitleLengthRule rule = new AttestationGroupTitleLengthRule(255);
        AttestationGroup item = AttestationGroups.newAttestationGroup("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
