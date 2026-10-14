package com.acme.finance.closeops.journal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalJournalDraftChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        RegionalJournalDraftChannelLengthRule rule = new RegionalJournalDraftChannelLengthRule(32);
        RegionalJournalDraft item = RegionalJournalDrafts.newRegionalJournalDraft("x", "y");
        item.setChannel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
