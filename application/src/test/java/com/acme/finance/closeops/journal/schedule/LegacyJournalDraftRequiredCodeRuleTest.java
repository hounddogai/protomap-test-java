package com.acme.finance.closeops.journal.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyJournalDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyJournalDraftRequiredCodeRule rule = new LegacyJournalDraftRequiredCodeRule("legacy journal draft needs this field");
        LegacyJournalDraft item = LegacyJournalDrafts.newLegacyJournalDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
