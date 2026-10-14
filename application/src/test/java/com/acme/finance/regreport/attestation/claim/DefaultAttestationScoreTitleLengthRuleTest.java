package com.acme.finance.regreport.attestation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultAttestationScoreTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        DefaultAttestationScoreTitleLengthRule rule = new DefaultAttestationScoreTitleLengthRule(86400);
        DefaultAttestationScore item = DefaultAttestationScores.newDefaultAttestationScore("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
