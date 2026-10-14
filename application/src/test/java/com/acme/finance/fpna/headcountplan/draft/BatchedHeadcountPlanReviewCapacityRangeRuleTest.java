package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedHeadcountPlanReviewCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        BatchedHeadcountPlanReviewCapacityRangeRule rule = new BatchedHeadcountPlanReviewCapacityRangeRule(16, 3600);
        BatchedHeadcountPlanReview item = BatchedHeadcountPlanReviews.newBatchedHeadcountPlanReview("x", "y");
        item.setCapacity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
