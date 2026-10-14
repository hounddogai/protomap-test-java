package com.acme.finance.spendctl.approvalchain.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainClaimLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ApprovalChainClaimLabelLengthRule rule = new ApprovalChainClaimLabelLengthRule(86400);
        ApprovalChainClaim item = ApprovalChainClaims.newApprovalChainClaim("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
