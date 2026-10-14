package com.acme.finance.spendctl.approvalchain.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ApprovalChainDigestRequiredCodeRule rule = new ApprovalChainDigestRequiredCodeRule("approval chain digest needs this field");
        ApprovalChainDigest item = ApprovalChainDigests.newApprovalChainDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
