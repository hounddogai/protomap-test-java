package com.acme.finance.taxops.filing.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingEntryExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        FilingEntryExpiresAtRangeRule rule = new FilingEntryExpiresAtRangeRule(64, 255);
        FilingEntry item = FilingEntries.newFilingEntry("x", "y");
        item.setExpiresAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
