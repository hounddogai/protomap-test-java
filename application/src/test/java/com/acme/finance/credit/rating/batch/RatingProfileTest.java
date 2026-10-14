package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingProfileTest {
    @Test
    void startsInRequested() {
        RatingProfile item = RatingProfiles.newRatingProfile("code-433", "title-85");
        assertEquals(RatingProfileStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        RatingProfile item = RatingProfiles.newRatingProfile("code-433", "title-85");
        try {
            item.moveTo(RatingProfileStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingProfileStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RatingProfile item = RatingProfiles.newRatingProfile("code-433", "title-85");
        item.setStatus(RatingProfileStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingProfileStatus.REQUESTED), "move");
    }
}
