package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledApprovalChainOverrideLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ScheduledApprovalChainOverrideLabelLengthRule rule = new ScheduledApprovalChainOverrideLabelLengthRule(16);
        ScheduledApprovalChainOverride item = ScheduledApprovalChainOverrides.newScheduledApprovalChainOverride("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
