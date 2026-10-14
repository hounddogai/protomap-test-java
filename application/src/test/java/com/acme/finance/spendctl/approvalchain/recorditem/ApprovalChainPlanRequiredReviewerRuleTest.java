package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainPlanRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        ApprovalChainPlanRequiredReviewerRule rule = new ApprovalChainPlanRequiredReviewerRule("approval chain plan needs this field");
        ApprovalChainPlan item = ApprovalChainPlans.newApprovalChainPlan("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
