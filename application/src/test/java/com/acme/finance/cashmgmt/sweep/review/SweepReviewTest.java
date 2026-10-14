package com.acme.finance.cashmgmt.sweep.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepReviewTest {
    @Test
    void startsInPlanned() {
        SweepReview item = SweepReviews.newSweepReview("code-941", "title-866");
        assertEquals(SweepReviewStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        SweepReview item = SweepReviews.newSweepReview("code-941", "title-866");
        try {
            item.moveTo(SweepReviewStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepReviewStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SweepReview item = SweepReviews.newSweepReview("code-941", "title-866");
        item.setStatus(SweepReviewStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepReviewStatus.PLANNED), "move");
    }
}
