package com.acme.finance.spendctl.approvalchain.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedApprovalChainCyclePriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        BatchedApprovalChainCyclePriorityRangeRule rule = new BatchedApprovalChainCyclePriorityRangeRule(80, 1000);
        BatchedApprovalChainCycle item = BatchedApprovalChainCycles.newBatchedApprovalChainCycle("x", "y");
        item.setPriority(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
