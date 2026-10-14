package com.acme.finance.regreport.attestation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultAttestationScoreFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        DefaultAttestationScoreFloorValueRangeRule rule = new DefaultAttestationScoreFloorValueRangeRule(0.6, 2222.2);
        DefaultAttestationScore item = DefaultAttestationScores.newDefaultAttestationScore("x", "y");
        item.setFloorValue(2223.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
