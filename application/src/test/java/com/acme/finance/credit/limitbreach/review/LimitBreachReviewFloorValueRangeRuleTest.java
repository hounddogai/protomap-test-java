package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachReviewFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        LimitBreachReviewFloorValueRangeRule rule = new LimitBreachReviewFloorValueRangeRule(7.5, 4380.5);
        LimitBreachReview item = LimitBreachReviews.newLimitBreachReview("x", "y");
        item.setFloorValue(4382.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
