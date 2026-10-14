package com.acme.finance.cashmgmt.sweep.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepReviewRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        SweepReviewRequiredTitleRule rule = new SweepReviewRequiredTitleRule("sweep review needs this field");
        SweepReview item = SweepReviews.newSweepReview("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
