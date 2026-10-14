package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalApprovalChainProfileTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        GlobalApprovalChainProfileTaxRateRangeRule rule = new GlobalApprovalChainProfileTaxRateRangeRule(0.7, 4372.4);
        GlobalApprovalChainProfile item = GlobalApprovalChainProfiles.newGlobalApprovalChainProfile("x", "y");
        item.setTaxRate(4373.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
