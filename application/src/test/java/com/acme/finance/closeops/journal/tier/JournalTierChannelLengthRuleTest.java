package com.acme.finance.closeops.journal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalTierChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        JournalTierChannelLengthRule rule = new JournalTierChannelLengthRule(64);
        JournalTier item = JournalTiers.newJournalTier("x", "y");
        item.setChannel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
