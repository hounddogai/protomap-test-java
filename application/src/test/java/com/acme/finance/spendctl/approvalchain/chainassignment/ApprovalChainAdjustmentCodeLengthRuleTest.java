package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainAdjustmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ApprovalChainAdjustmentCodeLengthRule rule = new ApprovalChainAdjustmentCodeLengthRule(86400);
        ApprovalChainAdjustment item = ApprovalChainAdjustments.newApprovalChainAdjustment("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
