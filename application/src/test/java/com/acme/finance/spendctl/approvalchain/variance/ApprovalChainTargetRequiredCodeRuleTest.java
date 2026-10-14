package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ApprovalChainTargetRequiredCodeRule rule = new ApprovalChainTargetRequiredCodeRule("approval chain target needs this field");
        ApprovalChainTarget item = ApprovalChainTargets.newApprovalChainTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
