package com.acme.finance.closeops.journal.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredJournalSummaryRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        TieredJournalSummaryRequiredTitleRule rule = new TieredJournalSummaryRequiredTitleRule("tiered journal summary needs this field");
        TieredJournalSummary item = TieredJournalSummaries.newTieredJournalSummary("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
