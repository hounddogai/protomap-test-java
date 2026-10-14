package com.acme.finance.regreport.attestation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultAttestationScoreMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        DefaultAttestationScoreMinimumRangeRule rule = new DefaultAttestationScoreMinimumRangeRule(7.3, 901.1);
        DefaultAttestationScore item = DefaultAttestationScores.newDefaultAttestationScore("x", "y");
        item.setMinimum(902.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
