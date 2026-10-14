package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavDraftBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        NavDraftBatchSizeRangeRule rule = new NavDraftBatchSizeRangeRule(80, 86400);
        NavDraft item = NavDrafts.newNavDraft("x", "y");
        item.setBatchSize(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
