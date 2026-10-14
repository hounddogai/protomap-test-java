package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanReviewExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        HeadcountPlanReviewExternalRefLengthRule rule = new HeadcountPlanReviewExternalRefLengthRule(32);
        HeadcountPlanReview item = HeadcountPlanReviews.newHeadcountPlanReview("x", "y");
        item.setExternalRef("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
