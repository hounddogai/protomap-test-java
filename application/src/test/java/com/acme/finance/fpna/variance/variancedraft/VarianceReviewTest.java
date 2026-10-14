package com.acme.finance.fpna.variance.variancedraft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceReviewTest {
    @Test
    void startsInPlanned() {
        VarianceReview item = VarianceReviews.newVarianceReview("code-188", "name-827");
        assertEquals(VarianceReviewStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        VarianceReview item = VarianceReviews.newVarianceReview("code-188", "name-827");
        try {
            item.moveTo(VarianceReviewStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceReviewStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        VarianceReview item = VarianceReviews.newVarianceReview("code-188", "name-827");
        item.setStatus(VarianceReviewStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceReviewStatus.PLANNED), "move");
    }
}
