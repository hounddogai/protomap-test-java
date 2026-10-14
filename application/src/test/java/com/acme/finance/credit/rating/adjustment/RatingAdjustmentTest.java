package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingAdjustmentTest {
    @Test
    void startsInProposed() {
        RatingAdjustment item = RatingAdjustments.newRatingAdjustment("code-695", "name-850");
        assertEquals(RatingAdjustmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        RatingAdjustment item = RatingAdjustments.newRatingAdjustment("code-695", "name-850");
        try {
            item.moveTo(RatingAdjustmentStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingAdjustmentStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RatingAdjustment item = RatingAdjustments.newRatingAdjustment("code-695", "name-850");
        item.setStatus(RatingAdjustmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingAdjustmentStatus.PROPOSED), "move");
    }
}
