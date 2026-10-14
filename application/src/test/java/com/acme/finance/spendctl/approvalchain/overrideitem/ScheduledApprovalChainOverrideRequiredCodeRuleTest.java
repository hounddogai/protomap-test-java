package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledApprovalChainOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduledApprovalChainOverrideRequiredCodeRule rule = new ScheduledApprovalChainOverrideRequiredCodeRule("scheduled approval chain override needs an entry");
        ScheduledApprovalChainOverride item = ScheduledApprovalChainOverrides.newScheduledApprovalChainOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
