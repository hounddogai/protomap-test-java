package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionReviewValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        PlanVersionReviewValueDateRangeRule rule = new PlanVersionReviewValueDateRangeRule(64, 3600);
        PlanVersionReview item = PlanVersionReviews.newPlanVersionReview("x", "y");
        item.setValueDate(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
