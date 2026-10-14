package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationTierCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AttestationTierCodeLengthRule rule = new AttestationTierCodeLengthRule(3600);
        AttestationTier item = AttestationTiers.newAttestationTier("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
