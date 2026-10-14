package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingConsolidationDraftCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        PendingConsolidationDraftCeilingRangeRule rule = new PendingConsolidationDraftCeilingRangeRule(6.2, 2822.9);
        PendingConsolidationDraft item = PendingConsolidationDrafts.newPendingConsolidationDraft("x", "y");
        item.setCeiling(2824.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
