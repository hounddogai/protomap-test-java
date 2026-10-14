package com.acme.finance.closeops.journal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalTierRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        JournalTierRequiredChannelRule rule = new JournalTierRequiredChannelRule("journal tier needs an entry");
        JournalTier item = JournalTiers.newJournalTier("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
