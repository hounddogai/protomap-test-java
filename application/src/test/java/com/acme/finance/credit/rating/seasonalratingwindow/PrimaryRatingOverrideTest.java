package com.acme.finance.credit.rating.seasonalratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryRatingOverrideTest {
    @Test
    void startsInRequested() {
        PrimaryRatingOverride item = PrimaryRatingOverrides.newPrimaryRatingOverride("code-704", "name-728");
        assertEquals(PrimaryRatingOverrideStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PrimaryRatingOverride item = PrimaryRatingOverrides.newPrimaryRatingOverride("code-704", "name-728");
        try {
            item.moveTo(PrimaryRatingOverrideStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryRatingOverrideStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PrimaryRatingOverride item = PrimaryRatingOverrides.newPrimaryRatingOverride("code-704", "name-728");
        item.setStatus(PrimaryRatingOverrideStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryRatingOverrideStatus.REQUESTED), "move");
    }
}
