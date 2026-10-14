package com.acme.finance.closeops.journal.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalJournalDraftStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        SeasonalJournalDraftStartsAtRangeRule rule = new SeasonalJournalDraftStartsAtRangeRule(16, 80);
        SeasonalJournalDraft item = SeasonalJournalDrafts.newSeasonalJournalDraft("x", "y");
        item.setStartsAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
