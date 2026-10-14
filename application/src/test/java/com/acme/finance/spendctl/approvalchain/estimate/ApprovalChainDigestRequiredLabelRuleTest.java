package com.acme.finance.spendctl.approvalchain.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainDigestRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ApprovalChainDigestRequiredLabelRule rule = new ApprovalChainDigestRequiredLabelRule("approval chain digest needs a value");
        ApprovalChainDigest item = ApprovalChainDigests.newApprovalChainDigest("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
