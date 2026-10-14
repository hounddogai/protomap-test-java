package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainTargetRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        ApprovalChainTargetRequiredTimezoneRule rule = new ApprovalChainTargetRequiredTimezoneRule("approval chain target needs this field");
        ApprovalChainTarget item = ApprovalChainTargets.newApprovalChainTarget("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
