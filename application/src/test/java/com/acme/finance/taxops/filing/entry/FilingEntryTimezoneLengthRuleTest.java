package com.acme.finance.taxops.filing.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingEntryTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        FilingEntryTimezoneLengthRule rule = new FilingEntryTimezoneLengthRule(255);
        FilingEntry item = FilingEntries.newFilingEntry("x", "y");
        item.setTimezone("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
