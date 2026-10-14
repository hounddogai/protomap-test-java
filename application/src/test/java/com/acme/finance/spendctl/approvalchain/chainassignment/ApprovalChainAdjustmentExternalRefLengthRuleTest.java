package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainAdjustmentExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        ApprovalChainAdjustmentExternalRefLengthRule rule = new ApprovalChainAdjustmentExternalRefLengthRule(32);
        ApprovalChainAdjustment item = ApprovalChainAdjustments.newApprovalChainAdjustment("x", "y");
        item.setExternalRef("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
