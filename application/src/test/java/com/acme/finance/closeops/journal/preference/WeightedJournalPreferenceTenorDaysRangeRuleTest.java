package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedJournalPreferenceTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        WeightedJournalPreferenceTenorDaysRangeRule rule = new WeightedJournalPreferenceTenorDaysRangeRule(32, 80);
        WeightedJournalPreference item = WeightedJournalPreferences.newWeightedJournalPreference("x", "y");
        item.setTenorDays(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
