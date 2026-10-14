package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalThresholdUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        JournalThresholdUnitLengthRule rule = new JournalThresholdUnitLengthRule(1000);
        JournalThreshold item = JournalThresholds.newJournalThreshold("x", "y");
        item.setUnit("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
