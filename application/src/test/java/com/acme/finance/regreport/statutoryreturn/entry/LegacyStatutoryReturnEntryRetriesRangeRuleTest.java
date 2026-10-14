package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnEntryRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        LegacyStatutoryReturnEntryRetriesRangeRule rule = new LegacyStatutoryReturnEntryRetriesRangeRule(16, 80);
        LegacyStatutoryReturnEntry item = LegacyStatutoryReturnEntries.newLegacyStatutoryReturnEntry("x", "y");
        item.setRetries(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
