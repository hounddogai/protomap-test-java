package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalApprovalChainProfileMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        GlobalApprovalChainProfileMinimumRangeRule rule = new GlobalApprovalChainProfileMinimumRangeRule(0.1, 3973.9);
        GlobalApprovalChainProfile item = GlobalApprovalChainProfiles.newGlobalApprovalChainProfile("x", "y");
        item.setMinimum(3975.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
