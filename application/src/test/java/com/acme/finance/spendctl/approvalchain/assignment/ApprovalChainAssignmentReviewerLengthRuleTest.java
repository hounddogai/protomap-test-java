package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainAssignmentReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        ApprovalChainAssignmentReviewerLengthRule rule = new ApprovalChainAssignmentReviewerLengthRule(64);
        ApprovalChainAssignment item = ApprovalChainAssignments.newApprovalChainAssignment("x", "y");
        item.setReviewer("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
