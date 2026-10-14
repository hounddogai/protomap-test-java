package com.acme.finance.cashmgmt.sweep.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepReviewFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        SweepReviewFloorValueRangeRule rule = new SweepReviewFloorValueRangeRule(7.5, 3096.0);
        SweepReview item = SweepReviews.newSweepReview("x", "y");
        item.setFloorValue(3097.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
