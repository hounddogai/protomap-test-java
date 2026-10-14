package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainAdjustmentRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        ApprovalChainAdjustmentRevisionRangeRule rule = new ApprovalChainAdjustmentRevisionRangeRule(255, 3600);
        ApprovalChainAdjustment item = ApprovalChainAdjustments.newApprovalChainAdjustment("x", "y");
        item.setRevision(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
