package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalThresholdLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        JournalThresholdLocaleLengthRule rule = new JournalThresholdLocaleLengthRule(120);
        JournalThreshold item = JournalThresholds.newJournalThreshold("x", "y");
        item.setLocale("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
