package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedConsolidationTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedConsolidationTargetRequiredCodeRule rule = new BatchedConsolidationTargetRequiredCodeRule("batched consolidation target needs an entry");
        BatchedConsolidationTarget item = BatchedConsolidationTargets.newBatchedConsolidationTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
