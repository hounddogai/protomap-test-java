package com.acme.finance.closeops.journal.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalTierRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        JournalTierRetriesRangeRule rule = new JournalTierRetriesRangeRule(32, 32);
        JournalTier item = JournalTiers.newJournalTier("x", "y");
        item.setRetries(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
