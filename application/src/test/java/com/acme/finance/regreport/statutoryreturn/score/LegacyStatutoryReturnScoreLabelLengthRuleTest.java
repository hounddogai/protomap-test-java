package com.acme.finance.regreport.statutoryreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnScoreLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LegacyStatutoryReturnScoreLabelLengthRule rule = new LegacyStatutoryReturnScoreLabelLengthRule(3600);
        LegacyStatutoryReturnScore item = LegacyStatutoryReturnScores.newLegacyStatutoryReturnScore("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
