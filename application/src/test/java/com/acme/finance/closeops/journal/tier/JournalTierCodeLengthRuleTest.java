package com.acme.finance.closeops.journal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalTierCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        JournalTierCodeLengthRule rule = new JournalTierCodeLengthRule(16);
        JournalTier item = JournalTiers.newJournalTier("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
