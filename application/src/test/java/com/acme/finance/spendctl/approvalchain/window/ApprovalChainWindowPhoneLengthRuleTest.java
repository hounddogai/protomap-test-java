package com.acme.finance.spendctl.approvalchain.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainWindowPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        ApprovalChainWindowPhoneLengthRule rule = new ApprovalChainWindowPhoneLengthRule(86400);
        ApprovalChainWindow item = ApprovalChainWindows.newApprovalChainWindow("x", "y");
        item.setPhone("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
