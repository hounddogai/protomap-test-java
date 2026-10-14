package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedJournalPreferenceNameLengthRuleTest {
    @Test
    void flagsALongName() {
        WeightedJournalPreferenceNameLengthRule rule = new WeightedJournalPreferenceNameLengthRule(1000);
        WeightedJournalPreference item = WeightedJournalPreferences.newWeightedJournalPreference("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
