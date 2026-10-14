package com.acme.finance.spendctl.approvalchain.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainWindowStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        ApprovalChainWindowStartsAtRangeRule rule = new ApprovalChainWindowStartsAtRangeRule(1000, 1000);
        ApprovalChainWindow item = ApprovalChainWindows.newApprovalChainWindow("x", "y");
        item.setStartsAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
