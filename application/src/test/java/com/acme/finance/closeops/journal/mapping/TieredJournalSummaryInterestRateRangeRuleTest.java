package com.acme.finance.closeops.journal.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredJournalSummaryInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        TieredJournalSummaryInterestRateRangeRule rule = new TieredJournalSummaryInterestRateRangeRule(8.1, 1522.5);
        TieredJournalSummary item = TieredJournalSummaries.newTieredJournalSummary("x", "y");
        item.setInterestRate(1524.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
