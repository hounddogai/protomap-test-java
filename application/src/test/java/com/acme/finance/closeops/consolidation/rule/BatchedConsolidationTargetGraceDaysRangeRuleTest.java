package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedConsolidationTargetGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        BatchedConsolidationTargetGraceDaysRangeRule rule = new BatchedConsolidationTargetGraceDaysRangeRule(80, 120);
        BatchedConsolidationTarget item = BatchedConsolidationTargets.newBatchedConsolidationTarget("x", "y");
        item.setGraceDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
