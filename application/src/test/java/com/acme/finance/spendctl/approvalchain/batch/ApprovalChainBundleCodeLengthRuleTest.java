package com.acme.finance.spendctl.approvalchain.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainBundleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ApprovalChainBundleCodeLengthRule rule = new ApprovalChainBundleCodeLengthRule(3600);
        ApprovalChainBundle item = ApprovalChainBundles.newApprovalChainBundle("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
