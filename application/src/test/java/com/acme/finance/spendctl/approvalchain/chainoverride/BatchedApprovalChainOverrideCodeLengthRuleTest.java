package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedApprovalChainOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedApprovalChainOverrideCodeLengthRule rule = new BatchedApprovalChainOverrideCodeLengthRule(80);
        BatchedApprovalChainOverride item = BatchedApprovalChainOverrides.newBatchedApprovalChainOverride("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
