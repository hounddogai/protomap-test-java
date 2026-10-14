package com.acme.finance.closeops.journal.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultJournalPreferenceWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        DefaultJournalPreferenceWeightRangeRule rule = new DefaultJournalPreferenceWeightRangeRule(7.8, 3586.0);
        DefaultJournalPreference item = DefaultJournalPreferences.newDefaultJournalPreference("x", "y");
        item.setWeight(3587.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
