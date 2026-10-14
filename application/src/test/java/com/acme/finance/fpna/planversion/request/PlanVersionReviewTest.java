package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionReviewTest {
    @Test
    void startsInOpen() {
        PlanVersionReview item = PlanVersionReviews.newPlanVersionReview("code-352", "title-253");
        assertEquals(PlanVersionReviewStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        PlanVersionReview item = PlanVersionReviews.newPlanVersionReview("code-352", "title-253");
        try {
            item.moveTo(PlanVersionReviewStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionReviewStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PlanVersionReview item = PlanVersionReviews.newPlanVersionReview("code-352", "title-253");
        item.setStatus(PlanVersionReviewStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionReviewStatus.OPEN), "move");
    }
}
