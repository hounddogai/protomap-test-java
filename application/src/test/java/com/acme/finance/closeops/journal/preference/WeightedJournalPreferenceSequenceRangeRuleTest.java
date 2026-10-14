package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedJournalPreferenceSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        WeightedJournalPreferenceSequenceRangeRule rule = new WeightedJournalPreferenceSequenceRangeRule(80, 1000);
        WeightedJournalPreference item = WeightedJournalPreferences.newWeightedJournalPreference("x", "y");
        item.setSequence(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
