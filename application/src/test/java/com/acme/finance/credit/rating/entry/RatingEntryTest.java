package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingEntryTest {
    @Test
    void startsInRequested() {
        RatingEntry item = RatingEntries.newRatingEntry("code-254", "title-254");
        assertEquals(RatingEntryStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        RatingEntry item = RatingEntries.newRatingEntry("code-254", "title-254");
        try {
            item.moveTo(RatingEntryStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingEntryStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RatingEntry item = RatingEntries.newRatingEntry("code-254", "title-254");
        item.setStatus(RatingEntryStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingEntryStatus.REQUESTED), "move");
    }
}
