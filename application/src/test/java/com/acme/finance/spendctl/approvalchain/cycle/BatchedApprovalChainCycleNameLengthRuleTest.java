package com.acme.finance.spendctl.approvalchain.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedApprovalChainCycleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        BatchedApprovalChainCycleNameLengthRule rule = new BatchedApprovalChainCycleNameLengthRule(64);
        BatchedApprovalChainCycle item = BatchedApprovalChainCycles.newBatchedApprovalChainCycle("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
