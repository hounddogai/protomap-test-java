package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanReviewRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        HeadcountPlanReviewRequiredTitleRule rule = new HeadcountPlanReviewRequiredTitleRule("headcount plan review needs this field");
        HeadcountPlanReview item = HeadcountPlanReviews.newHeadcountPlanReview("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
