package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultApprovalChainProfileGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        DefaultApprovalChainProfileGraceDaysRangeRule rule = new DefaultApprovalChainProfileGraceDaysRangeRule(64, 3600);
        DefaultApprovalChainProfile item = DefaultApprovalChainProfiles.newDefaultApprovalChainProfile("x", "y");
        item.setGraceDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
