package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedConsolidationTargetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedConsolidationTargetCodeLengthRule rule = new BatchedConsolidationTargetCodeLengthRule(3600);
        BatchedConsolidationTarget item = BatchedConsolidationTargets.newBatchedConsolidationTarget("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
