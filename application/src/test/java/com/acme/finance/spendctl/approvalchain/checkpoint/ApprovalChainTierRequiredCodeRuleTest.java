package com.acme.finance.spendctl.approvalchain.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ApprovalChainTierRequiredCodeRule rule = new ApprovalChainTierRequiredCodeRule("approval chain tier needs a value");
        ApprovalChainTier item = ApprovalChainTiers.newApprovalChainTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
