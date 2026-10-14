package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainAssignmentRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        ApprovalChainAssignmentRequiredReviewerRule rule = new ApprovalChainAssignmentRequiredReviewerRule("approval chain assignment needs this field");
        ApprovalChainAssignment item = ApprovalChainAssignments.newApprovalChainAssignment("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
