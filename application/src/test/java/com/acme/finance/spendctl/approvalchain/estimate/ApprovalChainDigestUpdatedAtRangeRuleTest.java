package com.acme.finance.spendctl.approvalchain.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainDigestUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        ApprovalChainDigestUpdatedAtRangeRule rule = new ApprovalChainDigestUpdatedAtRangeRule(32, 80);
        ApprovalChainDigest item = ApprovalChainDigests.newApprovalChainDigest("x", "y");
        item.setUpdatedAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
