package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainAdjustmentCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        ApprovalChainAdjustmentCostCenterLengthRule rule = new ApprovalChainAdjustmentCostCenterLengthRule(80);
        ApprovalChainAdjustment item = ApprovalChainAdjustments.newApprovalChainAdjustment("x", "y");
        item.setCostCenter("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
