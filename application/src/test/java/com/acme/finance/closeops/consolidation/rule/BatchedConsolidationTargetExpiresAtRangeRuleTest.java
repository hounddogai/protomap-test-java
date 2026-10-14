package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedConsolidationTargetExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        BatchedConsolidationTargetExpiresAtRangeRule rule = new BatchedConsolidationTargetExpiresAtRangeRule(120, 86400);
        BatchedConsolidationTarget item = BatchedConsolidationTargets.newBatchedConsolidationTarget("x", "y");
        item.setExpiresAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
