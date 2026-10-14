package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnEntryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyStatutoryReturnEntryCodeLengthRule rule = new LegacyStatutoryReturnEntryCodeLengthRule(86400);
        LegacyStatutoryReturnEntry item = LegacyStatutoryReturnEntries.newLegacyStatutoryReturnEntry("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
