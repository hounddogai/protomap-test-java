package com.acme.finance.closeops.journal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalJournalDraftRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        RegionalJournalDraftRequiredChannelRule rule = new RegionalJournalDraftRequiredChannelRule("regional journal draft needs this field");
        RegionalJournalDraft item = RegionalJournalDrafts.newRegionalJournalDraft("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
