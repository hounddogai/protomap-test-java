package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedApprovalChainClaimRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        WeightedApprovalChainClaimRequiredTitleRule rule = new WeightedApprovalChainClaimRequiredTitleRule("weighted approval chain claim needs a value");
        WeightedApprovalChainClaim item = WeightedApprovalChainClaims.newWeightedApprovalChainClaim("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
