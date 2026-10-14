package com.acme.finance.spendctl.approvalchain.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainClaimQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        ApprovalChainClaimQuantityRangeRule rule = new ApprovalChainClaimQuantityRangeRule(120, 86400);
        ApprovalChainClaim item = ApprovalChainClaims.newApprovalChainClaim("x", "y");
        item.setQuantity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
