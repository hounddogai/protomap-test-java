package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledApprovalChainOverrideEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        ScheduledApprovalChainOverrideEndsAtRangeRule rule = new ScheduledApprovalChainOverrideEndsAtRangeRule(32, 80);
        ScheduledApprovalChainOverride item = ScheduledApprovalChainOverrides.newScheduledApprovalChainOverride("x", "y");
        item.setEndsAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
