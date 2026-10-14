package com.acme.finance.spendctl.approvalchain.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedApprovalChainCycleRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        BatchedApprovalChainCycleRequiredReviewerRule rule = new BatchedApprovalChainCycleRequiredReviewerRule("batched approval chain cycle needs an entry");
        BatchedApprovalChainCycle item = BatchedApprovalChainCycles.newBatchedApprovalChainCycle("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
