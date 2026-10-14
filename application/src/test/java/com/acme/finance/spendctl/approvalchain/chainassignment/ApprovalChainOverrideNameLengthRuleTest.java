package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainOverrideNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ApprovalChainOverrideNameLengthRule rule = new ApprovalChainOverrideNameLengthRule(3600);
        ApprovalChainOverride item = ApprovalChainOverrides.newApprovalChainOverride("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
