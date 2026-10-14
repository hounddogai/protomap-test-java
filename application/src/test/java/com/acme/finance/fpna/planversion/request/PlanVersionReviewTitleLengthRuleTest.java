package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionReviewTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PlanVersionReviewTitleLengthRule rule = new PlanVersionReviewTitleLengthRule(32);
        PlanVersionReview item = PlanVersionReviews.newPlanVersionReview("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
