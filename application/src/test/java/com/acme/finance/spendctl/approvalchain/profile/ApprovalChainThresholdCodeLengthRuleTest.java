package com.acme.finance.spendctl.approvalchain.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainThresholdCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ApprovalChainThresholdCodeLengthRule rule = new ApprovalChainThresholdCodeLengthRule(32);
        ApprovalChainThreshold item = ApprovalChainThresholds.newApprovalChainThreshold("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
