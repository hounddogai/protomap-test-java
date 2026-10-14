package com.acme.finance.credit.creditline.lineplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineAssignmentReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        CreditLineAssignmentReviewerLengthRule rule = new CreditLineAssignmentReviewerLengthRule(3600);
        CreditLineAssignment item = CreditLineAssignments.newCreditLineAssignment("x", "y");
        item.setReviewer("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
