package com.acme.finance.closeops.journal.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultJournalPreferencePriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        DefaultJournalPreferencePriorityRangeRule rule = new DefaultJournalPreferencePriorityRangeRule(80, 3600);
        DefaultJournalPreference item = DefaultJournalPreferences.newDefaultJournalPreference("x", "y");
        item.setPriority(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
