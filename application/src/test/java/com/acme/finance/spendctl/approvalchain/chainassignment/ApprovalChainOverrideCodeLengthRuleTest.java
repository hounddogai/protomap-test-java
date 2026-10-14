package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ApprovalChainOverrideCodeLengthRule rule = new ApprovalChainOverrideCodeLengthRule(120);
        ApprovalChainOverride item = ApprovalChainOverrides.newApprovalChainOverride("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
