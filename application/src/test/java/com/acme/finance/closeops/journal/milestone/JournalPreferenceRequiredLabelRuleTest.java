package com.acme.finance.closeops.journal.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalPreferenceRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        JournalPreferenceRequiredLabelRule rule = new JournalPreferenceRequiredLabelRule("journal preference needs a value");
        JournalPreference item = JournalPreferences.newJournalPreference("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
