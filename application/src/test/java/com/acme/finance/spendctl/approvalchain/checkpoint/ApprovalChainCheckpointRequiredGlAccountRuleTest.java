package com.acme.finance.spendctl.approvalchain.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainCheckpointRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        ApprovalChainCheckpointRequiredGlAccountRule rule = new ApprovalChainCheckpointRequiredGlAccountRule("approval chain checkpoint needs this field");
        ApprovalChainCheckpoint item = ApprovalChainCheckpoints.newApprovalChainCheckpoint("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
