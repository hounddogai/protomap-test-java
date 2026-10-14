package com.acme.finance.credit.rating.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingTargetTest {
    @Test
    void startsInIdle() {
        RatingTarget item = RatingTargets.newRatingTarget("code-200", "label-991");
        assertEquals(RatingTargetStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        RatingTarget item = RatingTargets.newRatingTarget("code-200", "label-991");
        try {
            item.moveTo(RatingTargetStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingTargetStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RatingTarget item = RatingTargets.newRatingTarget("code-200", "label-991");
        item.setStatus(RatingTargetStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingTargetStatus.IDLE), "move");
    }
}
