package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedJournalPreferenceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedJournalPreferenceRequiredCodeRule rule = new WeightedJournalPreferenceRequiredCodeRule("weighted journal preference needs an entry");
        WeightedJournalPreference item = WeightedJournalPreferences.newWeightedJournalPreference("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
