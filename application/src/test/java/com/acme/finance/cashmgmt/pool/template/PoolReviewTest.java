package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolReviewTest {
    @Test
    void startsInIdle() {
        PoolReview item = PoolReviews.newPoolReview("code-197", "name-699");
        assertEquals(PoolReviewStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        PoolReview item = PoolReviews.newPoolReview("code-197", "name-699");
        try {
            item.moveTo(PoolReviewStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolReviewStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PoolReview item = PoolReviews.newPoolReview("code-197", "name-699");
        item.setStatus(PoolReviewStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolReviewStatus.IDLE), "move");
    }
}
