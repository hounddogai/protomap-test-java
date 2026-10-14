package com.acme.finance.spendctl.approvalchain.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainCheckpointMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        ApprovalChainCheckpointMinimumRangeRule rule = new ApprovalChainCheckpointMinimumRangeRule(5.6, 4899.1);
        ApprovalChainCheckpoint item = ApprovalChainCheckpoints.newApprovalChainCheckpoint("x", "y");
        item.setMinimum(4900.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
