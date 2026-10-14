package com.acme.finance.revrec.performanceobligation.obligationentry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationReviewTest {
    @Test
    void startsInIdle() {
        PerformanceObligationReview item = PerformanceObligationReviews.newPerformanceObligationReview("code-87", "name-273");
        assertEquals(PerformanceObligationReviewStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        PerformanceObligationReview item = PerformanceObligationReviews.newPerformanceObligationReview("code-87", "name-273");
        try {
            item.moveTo(PerformanceObligationReviewStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PerformanceObligationReviewStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PerformanceObligationReview item = PerformanceObligationReviews.newPerformanceObligationReview("code-87", "name-273");
        item.setStatus(PerformanceObligationReviewStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PerformanceObligationReviewStatus.IDLE), "move");
    }
}
