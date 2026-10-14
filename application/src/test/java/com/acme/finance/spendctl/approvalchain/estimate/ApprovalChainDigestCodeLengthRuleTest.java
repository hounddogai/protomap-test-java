package com.acme.finance.spendctl.approvalchain.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ApprovalChainDigestCodeLengthRule rule = new ApprovalChainDigestCodeLengthRule(32);
        ApprovalChainDigest item = ApprovalChainDigests.newApprovalChainDigest("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
