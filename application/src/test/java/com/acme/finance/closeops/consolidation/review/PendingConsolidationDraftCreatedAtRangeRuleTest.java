package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingConsolidationDraftCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        PendingConsolidationDraftCreatedAtRangeRule rule = new PendingConsolidationDraftCreatedAtRangeRule(3600, 3600);
        PendingConsolidationDraft item = PendingConsolidationDrafts.newPendingConsolidationDraft("x", "y");
        item.setCreatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
