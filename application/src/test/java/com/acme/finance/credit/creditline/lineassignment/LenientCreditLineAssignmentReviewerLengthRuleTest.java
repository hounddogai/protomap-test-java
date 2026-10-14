package com.acme.finance.credit.creditline.lineassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientCreditLineAssignmentReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        LenientCreditLineAssignmentReviewerLengthRule rule = new LenientCreditLineAssignmentReviewerLengthRule(64);
        LenientCreditLineAssignment item = LenientCreditLineAssignments.newLenientCreditLineAssignment("x", "y");
        item.setReviewer("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
