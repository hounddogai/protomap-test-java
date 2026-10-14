package com.acme.finance.spendctl.approvalchain.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ApprovalChainThresholdRequiredCodeRule rule = new ApprovalChainThresholdRequiredCodeRule("approval chain threshold needs a value");
        ApprovalChainThreshold item = ApprovalChainThresholds.newApprovalChainThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
