package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationScoreChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        ConsolidationScoreChecksumLengthRule rule = new ConsolidationScoreChecksumLengthRule(16);
        ConsolidationScore item = ConsolidationScores.newConsolidationScore("x", "y");
        item.setChecksum("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
