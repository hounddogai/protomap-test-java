package com.acme.finance.closeops.journal.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalJournalDraftRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        SeasonalJournalDraftRequiredTitleRule rule = new SeasonalJournalDraftRequiredTitleRule("seasonal journal draft needs an entry");
        SeasonalJournalDraft item = SeasonalJournalDrafts.newSeasonalJournalDraft("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
