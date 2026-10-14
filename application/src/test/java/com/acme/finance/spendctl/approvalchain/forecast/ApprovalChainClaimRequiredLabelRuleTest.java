package com.acme.finance.spendctl.approvalchain.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainClaimRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ApprovalChainClaimRequiredLabelRule rule = new ApprovalChainClaimRequiredLabelRule("approval chain claim needs a value");
        ApprovalChainClaim item = ApprovalChainClaims.newApprovalChainClaim("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
