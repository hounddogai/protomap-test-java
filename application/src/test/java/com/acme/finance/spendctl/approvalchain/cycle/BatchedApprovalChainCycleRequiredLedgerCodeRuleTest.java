package com.acme.finance.spendctl.approvalchain.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedApprovalChainCycleRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        BatchedApprovalChainCycleRequiredLedgerCodeRule rule = new BatchedApprovalChainCycleRequiredLedgerCodeRule("batched approval chain cycle needs a value");
        BatchedApprovalChainCycle item = BatchedApprovalChainCycles.newBatchedApprovalChainCycle("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
