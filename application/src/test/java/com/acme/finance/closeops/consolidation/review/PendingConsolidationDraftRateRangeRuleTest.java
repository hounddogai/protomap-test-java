package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingConsolidationDraftRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        PendingConsolidationDraftRateRangeRule rule = new PendingConsolidationDraftRateRangeRule(8.8, 4325.5);
        PendingConsolidationDraft item = PendingConsolidationDrafts.newPendingConsolidationDraft("x", "y");
        item.setRate(4327.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
