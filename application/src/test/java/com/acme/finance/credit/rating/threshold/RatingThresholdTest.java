package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingThresholdTest {
    @Test
    void startsInProposed() {
        RatingThreshold item = RatingThresholds.newRatingThreshold("code-901", "name-700");
        assertEquals(RatingThresholdStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        RatingThreshold item = RatingThresholds.newRatingThreshold("code-901", "name-700");
        try {
            item.moveTo(RatingThresholdStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingThresholdStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RatingThreshold item = RatingThresholds.newRatingThreshold("code-901", "name-700");
        item.setStatus(RatingThresholdStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingThresholdStatus.PROPOSED), "move");
    }
}
