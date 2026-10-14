package com.acme.finance.spendctl.approvalchain.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainWindowExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        ApprovalChainWindowExternalRefLengthRule rule = new ApprovalChainWindowExternalRefLengthRule(16);
        ApprovalChainWindow item = ApprovalChainWindows.newApprovalChainWindow("x", "y");
        item.setExternalRef("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
