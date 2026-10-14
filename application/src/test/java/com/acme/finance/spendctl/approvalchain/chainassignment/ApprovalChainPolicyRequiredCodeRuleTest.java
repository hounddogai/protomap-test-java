package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ApprovalChainPolicyRequiredCodeRule rule = new ApprovalChainPolicyRequiredCodeRule("approval chain policy needs a value");
        ApprovalChainPolicy item = ApprovalChainPolicies.newApprovalChainPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
