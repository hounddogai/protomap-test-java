package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredSweepReviewTest {
    @Test
    void startsInCreated() {
        TieredSweepReview item = TieredSweepReviews.newTieredSweepReview("code-866", "name-645");
        assertEquals(TieredSweepReviewStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        TieredSweepReview item = TieredSweepReviews.newTieredSweepReview("code-866", "name-645");
        try {
            item.moveTo(TieredSweepReviewStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredSweepReviewStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TieredSweepReview item = TieredSweepReviews.newTieredSweepReview("code-866", "name-645");
        item.setStatus(TieredSweepReviewStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredSweepReviewStatus.CREATED), "move");
    }
}
