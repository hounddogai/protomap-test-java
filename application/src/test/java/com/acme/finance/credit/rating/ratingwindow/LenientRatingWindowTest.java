package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientRatingWindowTest {
    @Test
    void startsInNew() {
        LenientRatingWindow item = LenientRatingWindows.newLenientRatingWindow("code-689", "label-323");
        assertEquals(LenientRatingWindowStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        LenientRatingWindow item = LenientRatingWindows.newLenientRatingWindow("code-689", "label-323");
        try {
            item.moveTo(LenientRatingWindowStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientRatingWindowStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LenientRatingWindow item = LenientRatingWindows.newLenientRatingWindow("code-689", "label-323");
        item.setStatus(LenientRatingWindowStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientRatingWindowStatus.NEW), "move");
    }
}
