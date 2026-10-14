package com.acme.finance.closeops.journal.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultJournalPreferenceCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        DefaultJournalPreferenceCategoryLengthRule rule = new DefaultJournalPreferenceCategoryLengthRule(16);
        DefaultJournalPreference item = DefaultJournalPreferences.newDefaultJournalPreference("x", "y");
        item.setCategory("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
