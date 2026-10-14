package com.acme.finance.regreport.attestation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultAttestationScoreRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        DefaultAttestationScoreRequiredTitleRule rule = new DefaultAttestationScoreRequiredTitleRule("default attestation score needs an entry");
        DefaultAttestationScore item = DefaultAttestationScores.newDefaultAttestationScore("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
