package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedApprovalChainOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedApprovalChainOverrideRequiredCodeRule rule = new BatchedApprovalChainOverrideRequiredCodeRule("batched approval chain override needs this field");
        BatchedApprovalChainOverride item = BatchedApprovalChainOverrides.newBatchedApprovalChainOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
