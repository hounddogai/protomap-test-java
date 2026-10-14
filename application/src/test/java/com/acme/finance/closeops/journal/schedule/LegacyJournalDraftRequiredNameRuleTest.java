package com.acme.finance.closeops.journal.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyJournalDraftRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LegacyJournalDraftRequiredNameRule rule = new LegacyJournalDraftRequiredNameRule("legacy journal draft needs this field");
        LegacyJournalDraft item = LegacyJournalDrafts.newLegacyJournalDraft("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
