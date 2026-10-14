package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationTierTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AttestationTierTitleLengthRule rule = new AttestationTierTitleLengthRule(86400);
        AttestationTier item = AttestationTiers.newAttestationTier("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
