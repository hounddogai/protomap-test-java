package com.acme.finance.spendctl.approvalchain.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainClaimSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        ApprovalChainClaimSummaryLengthRule rule = new ApprovalChainClaimSummaryLengthRule(32);
        ApprovalChainClaim item = ApprovalChainClaims.newApprovalChainClaim("x", "y");
        item.setSummary("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
