package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingPreferenceTest {
    @Test
    void startsInNew() {
        RatingPreference item = RatingPreferences.newRatingPreference("code-728", "title-337");
        assertEquals(RatingPreferenceStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        RatingPreference item = RatingPreferences.newRatingPreference("code-728", "title-337");
        try {
            item.moveTo(RatingPreferenceStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingPreferenceStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RatingPreference item = RatingPreferences.newRatingPreference("code-728", "title-337");
        item.setStatus(RatingPreferenceStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingPreferenceStatus.NEW), "move");
    }
}
