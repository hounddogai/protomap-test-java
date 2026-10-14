package com.acme.finance.closeops.elimination.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationScoreTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        EliminationScoreTitleLengthRule rule = new EliminationScoreTitleLengthRule(16);
        EliminationScore item = EliminationScores.newEliminationScore("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
