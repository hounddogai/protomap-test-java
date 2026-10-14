package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainTargetEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        ApprovalChainTargetEndsAtRangeRule rule = new ApprovalChainTargetEndsAtRangeRule(64, 255);
        ApprovalChainTarget item = ApprovalChainTargets.newApprovalChainTarget("x", "y");
        item.setEndsAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
