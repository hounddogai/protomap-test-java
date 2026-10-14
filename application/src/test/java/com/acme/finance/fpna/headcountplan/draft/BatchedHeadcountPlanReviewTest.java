package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedHeadcountPlanReviewTest {
    @Test
    void startsInProposed() {
        BatchedHeadcountPlanReview item = BatchedHeadcountPlanReviews.newBatchedHeadcountPlanReview("code-497", "title-958");
        assertEquals(BatchedHeadcountPlanReviewStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        BatchedHeadcountPlanReview item = BatchedHeadcountPlanReviews.newBatchedHeadcountPlanReview("code-497", "title-958");
        try {
            item.moveTo(BatchedHeadcountPlanReviewStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedHeadcountPlanReviewStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        BatchedHeadcountPlanReview item = BatchedHeadcountPlanReviews.newBatchedHeadcountPlanReview("code-497", "title-958");
        item.setStatus(BatchedHeadcountPlanReviewStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedHeadcountPlanReviewStatus.PROPOSED), "move");
    }
}
