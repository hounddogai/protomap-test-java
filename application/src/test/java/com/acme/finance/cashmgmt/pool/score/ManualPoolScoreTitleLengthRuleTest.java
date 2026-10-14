package com.acme.finance.cashmgmt.pool.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPoolScoreTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ManualPoolScoreTitleLengthRule rule = new ManualPoolScoreTitleLengthRule(16);
        ManualPoolScore item = ManualPoolScores.newManualPoolScore("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
