package com.acme.finance.regreport.attestation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultAttestationScoreCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DefaultAttestationScoreCodeLengthRule rule = new DefaultAttestationScoreCodeLengthRule(1000);
        DefaultAttestationScore item = DefaultAttestationScores.newDefaultAttestationScore("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
