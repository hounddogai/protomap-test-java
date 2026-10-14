package com.acme.finance.closeops.journal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalJournalDraftRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RegionalJournalDraftRequiredTitleRule rule = new RegionalJournalDraftRequiredTitleRule("regional journal draft needs a value");
        RegionalJournalDraft item = RegionalJournalDrafts.newRegionalJournalDraft("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
