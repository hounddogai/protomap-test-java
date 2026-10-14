package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnEntryRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        LegacyStatutoryReturnEntryRequiredContactEmailRule rule = new LegacyStatutoryReturnEntryRequiredContactEmailRule("legacy statutory return entry needs this field");
        LegacyStatutoryReturnEntry item = LegacyStatutoryReturnEntries.newLegacyStatutoryReturnEntry("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
