package com.acme.finance.spendctl.approvalchain.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainBundleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ApprovalChainBundleLabelLengthRule rule = new ApprovalChainBundleLabelLengthRule(1000);
        ApprovalChainBundle item = ApprovalChainBundles.newApprovalChainBundle("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
