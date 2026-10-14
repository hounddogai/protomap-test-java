package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedHeadcountPlanReviewTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        BatchedHeadcountPlanReviewTitleLengthRule rule = new BatchedHeadcountPlanReviewTitleLengthRule(3600);
        BatchedHeadcountPlanReview item = BatchedHeadcountPlanReviews.newBatchedHeadcountPlanReview("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
