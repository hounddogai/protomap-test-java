package com.acme.finance.closeops.journal.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalJournalDraftRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        SeasonalJournalDraftRequiredNameRule rule = new SeasonalJournalDraftRequiredNameRule("seasonal journal draft needs this field");
        SeasonalJournalDraft item = SeasonalJournalDrafts.newSeasonalJournalDraft("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
