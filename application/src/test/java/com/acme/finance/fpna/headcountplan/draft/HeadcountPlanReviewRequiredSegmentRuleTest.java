package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanReviewRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        HeadcountPlanReviewRequiredSegmentRule rule = new HeadcountPlanReviewRequiredSegmentRule("headcount plan review needs a value");
        HeadcountPlanReview item = HeadcountPlanReviews.newHeadcountPlanReview("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
