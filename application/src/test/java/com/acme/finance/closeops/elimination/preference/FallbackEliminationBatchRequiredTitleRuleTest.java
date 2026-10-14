package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackEliminationBatchRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        FallbackEliminationBatchRequiredTitleRule rule = new FallbackEliminationBatchRequiredTitleRule("fallback elimination batch needs this field");
        FallbackEliminationBatch item = FallbackEliminationBatches.newFallbackEliminationBatch("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
