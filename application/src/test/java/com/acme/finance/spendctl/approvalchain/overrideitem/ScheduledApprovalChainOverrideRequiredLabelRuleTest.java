package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledApprovalChainOverrideRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ScheduledApprovalChainOverrideRequiredLabelRule rule = new ScheduledApprovalChainOverrideRequiredLabelRule("scheduled approval chain override needs a value");
        ScheduledApprovalChainOverride item = ScheduledApprovalChainOverrides.newScheduledApprovalChainOverride("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
