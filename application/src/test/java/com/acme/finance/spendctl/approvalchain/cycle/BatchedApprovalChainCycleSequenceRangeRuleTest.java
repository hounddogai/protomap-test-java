package com.acme.finance.spendctl.approvalchain.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedApprovalChainCycleSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        BatchedApprovalChainCycleSequenceRangeRule rule = new BatchedApprovalChainCycleSequenceRangeRule(1000, 86400);
        BatchedApprovalChainCycle item = BatchedApprovalChainCycles.newBatchedApprovalChainCycle("x", "y");
        item.setSequence(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
