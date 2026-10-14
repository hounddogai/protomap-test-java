package com.acme.finance.spendctl.approvalchain.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainCheckpointPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        ApprovalChainCheckpointPriorityRangeRule rule = new ApprovalChainCheckpointPriorityRangeRule(64, 1000);
        ApprovalChainCheckpoint item = ApprovalChainCheckpoints.newApprovalChainCheckpoint("x", "y");
        item.setPriority(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
