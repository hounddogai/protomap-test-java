package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedConsolidationTargetRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        BatchedConsolidationTargetRequiredTitleRule rule = new BatchedConsolidationTargetRequiredTitleRule("batched consolidation target needs this field");
        BatchedConsolidationTarget item = BatchedConsolidationTargets.newBatchedConsolidationTarget("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
