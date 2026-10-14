package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultApprovalChainProfileExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        DefaultApprovalChainProfileExpiresAtRangeRule rule = new DefaultApprovalChainProfileExpiresAtRangeRule(64, 3600);
        DefaultApprovalChainProfile item = DefaultApprovalChainProfiles.newDefaultApprovalChainProfile("x", "y");
        item.setExpiresAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
