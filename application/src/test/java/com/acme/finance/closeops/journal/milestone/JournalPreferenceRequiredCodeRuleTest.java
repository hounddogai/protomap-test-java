package com.acme.finance.closeops.journal.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalPreferenceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        JournalPreferenceRequiredCodeRule rule = new JournalPreferenceRequiredCodeRule("journal preference needs this field");
        JournalPreference item = JournalPreferences.newJournalPreference("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
