package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionReviewMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        PlanVersionReviewMarginRangeRule rule = new PlanVersionReviewMarginRangeRule(4.9, 2179.9);
        PlanVersionReview item = PlanVersionReviews.newPlanVersionReview("x", "y");
        item.setMargin(2181.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
