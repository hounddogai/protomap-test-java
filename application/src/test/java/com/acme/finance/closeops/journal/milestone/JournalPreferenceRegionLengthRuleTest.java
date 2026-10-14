package com.acme.finance.closeops.journal.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalPreferenceRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        JournalPreferenceRegionLengthRule rule = new JournalPreferenceRegionLengthRule(1000);
        JournalPreference item = JournalPreferences.newJournalPreference("x", "y");
        item.setRegion("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
