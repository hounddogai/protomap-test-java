package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingDigestTest {
    @Test
    void startsInIdle() {
        RatingDigest item = RatingDigests.newRatingDigest("code-190", "title-89");
        assertEquals(RatingDigestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        RatingDigest item = RatingDigests.newRatingDigest("code-190", "title-89");
        try {
            item.moveTo(RatingDigestStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingDigestStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RatingDigest item = RatingDigests.newRatingDigest("code-190", "title-89");
        item.setStatus(RatingDigestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingDigestStatus.IDLE), "move");
    }
}
