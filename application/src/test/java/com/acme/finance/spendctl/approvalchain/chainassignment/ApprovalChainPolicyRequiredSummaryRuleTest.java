package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainPolicyRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        ApprovalChainPolicyRequiredSummaryRule rule = new ApprovalChainPolicyRequiredSummaryRule("approval chain policy needs a value");
        ApprovalChainPolicy item = ApprovalChainPolicies.newApprovalChainPolicy("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
