package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainPolicyFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        ApprovalChainPolicyFxRateRangeRule rule = new ApprovalChainPolicyFxRateRangeRule(3.8, 3217.4);
        ApprovalChainPolicy item = ApprovalChainPolicies.newApprovalChainPolicy("x", "y");
        item.setFxRate(3218.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
