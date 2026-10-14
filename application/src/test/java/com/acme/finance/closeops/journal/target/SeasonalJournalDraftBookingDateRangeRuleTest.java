package com.acme.finance.closeops.journal.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalJournalDraftBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        SeasonalJournalDraftBookingDateRangeRule rule = new SeasonalJournalDraftBookingDateRangeRule(1000, 3600);
        SeasonalJournalDraft item = SeasonalJournalDrafts.newSeasonalJournalDraft("x", "y");
        item.setBookingDate(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
