package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnEntryTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LegacyStatutoryReturnEntryTitleLengthRule rule = new LegacyStatutoryReturnEntryTitleLengthRule(64);
        LegacyStatutoryReturnEntry item = LegacyStatutoryReturnEntries.newLegacyStatutoryReturnEntry("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
