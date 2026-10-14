package com.acme.finance.closeops.journal.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalJournalDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalJournalDraftRequiredCodeRule rule = new SeasonalJournalDraftRequiredCodeRule("seasonal journal draft needs a value");
        SeasonalJournalDraft item = SeasonalJournalDrafts.newSeasonalJournalDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
