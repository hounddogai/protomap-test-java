package com.acme.finance.cashmgmt.sweep.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepReviewCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SweepReviewCodeLengthRule rule = new SweepReviewCodeLengthRule(3600);
        SweepReview item = SweepReviews.newSweepReview("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
