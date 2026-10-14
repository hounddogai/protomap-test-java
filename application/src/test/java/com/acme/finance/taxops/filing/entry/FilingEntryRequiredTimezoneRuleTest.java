package com.acme.finance.taxops.filing.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingEntryRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        FilingEntryRequiredTimezoneRule rule = new FilingEntryRequiredTimezoneRule("filing entry needs this field");
        FilingEntry item = FilingEntries.newFilingEntry("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
