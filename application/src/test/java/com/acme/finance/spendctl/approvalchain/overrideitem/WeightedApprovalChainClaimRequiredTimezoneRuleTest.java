package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedApprovalChainClaimRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        WeightedApprovalChainClaimRequiredTimezoneRule rule = new WeightedApprovalChainClaimRequiredTimezoneRule("weighted approval chain claim needs a value");
        WeightedApprovalChainClaim item = WeightedApprovalChainClaims.newWeightedApprovalChainClaim("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
