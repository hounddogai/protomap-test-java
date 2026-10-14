package com.acme.finance.closeops.journal.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalPreferenceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        JournalPreferenceLabelLengthRule rule = new JournalPreferenceLabelLengthRule(1000);
        JournalPreference item = JournalPreferences.newJournalPreference("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
