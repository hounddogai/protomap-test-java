package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionReviewScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        PlanVersionReviewScoreRangeRule rule = new PlanVersionReviewScoreRangeRule(6.4, 4885.0);
        PlanVersionReview item = PlanVersionReviews.newPlanVersionReview("x", "y");
        item.setScore(4886.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
