package com.acme.finance.spendctl.approvalchain.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainTierRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        ApprovalChainTierRequiredUnitRule rule = new ApprovalChainTierRequiredUnitRule("approval chain tier needs a value");
        ApprovalChainTier item = ApprovalChainTiers.newApprovalChainTier("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
