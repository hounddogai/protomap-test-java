package com.acme.finance.credit.rating.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedRatingOverrideTest {
    @Test
    void startsInNew() {
        CappedRatingOverride item = CappedRatingOverrides.newCappedRatingOverride("code-985", "label-298");
        assertEquals(CappedRatingOverrideStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        CappedRatingOverride item = CappedRatingOverrides.newCappedRatingOverride("code-985", "label-298");
        try {
            item.moveTo(CappedRatingOverrideStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedRatingOverrideStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CappedRatingOverride item = CappedRatingOverrides.newCappedRatingOverride("code-985", "label-298");
        item.setStatus(CappedRatingOverrideStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedRatingOverrideStatus.NEW), "move");
    }
}
