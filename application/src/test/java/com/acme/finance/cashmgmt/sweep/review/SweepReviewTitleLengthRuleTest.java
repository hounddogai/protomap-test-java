package com.acme.finance.cashmgmt.sweep.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepReviewTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        SweepReviewTitleLengthRule rule = new SweepReviewTitleLengthRule(120);
        SweepReview item = SweepReviews.newSweepReview("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
