package com.acme.finance.closeops.elimination.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationScoreEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        EliminationScoreEntityCodeLengthRule rule = new EliminationScoreEntityCodeLengthRule(3600);
        EliminationScore item = EliminationScores.newEliminationScore("x", "y");
        item.setEntityCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
