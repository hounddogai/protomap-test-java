package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedHeadcountPlanReviewRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        BatchedHeadcountPlanReviewRequiredTitleRule rule = new BatchedHeadcountPlanReviewRequiredTitleRule("batched headcount plan review needs this field");
        BatchedHeadcountPlanReview item = BatchedHeadcountPlanReviews.newBatchedHeadcountPlanReview("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
