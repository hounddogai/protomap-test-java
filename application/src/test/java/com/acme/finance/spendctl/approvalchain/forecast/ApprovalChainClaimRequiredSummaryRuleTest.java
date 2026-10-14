package com.acme.finance.spendctl.approvalchain.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainClaimRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        ApprovalChainClaimRequiredSummaryRule rule = new ApprovalChainClaimRequiredSummaryRule("approval chain claim needs a value");
        ApprovalChainClaim item = ApprovalChainClaims.newApprovalChainClaim("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
