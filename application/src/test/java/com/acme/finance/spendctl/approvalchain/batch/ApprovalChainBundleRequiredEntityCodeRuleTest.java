package com.acme.finance.spendctl.approvalchain.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainBundleRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        ApprovalChainBundleRequiredEntityCodeRule rule = new ApprovalChainBundleRequiredEntityCodeRule("approval chain bundle needs this field");
        ApprovalChainBundle item = ApprovalChainBundles.newApprovalChainBundle("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
