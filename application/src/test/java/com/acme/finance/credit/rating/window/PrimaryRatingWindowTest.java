package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryRatingWindowTest {
    @Test
    void startsInNew() {
        PrimaryRatingWindow item = PrimaryRatingWindows.newPrimaryRatingWindow("code-724", "name-169");
        assertEquals(PrimaryRatingWindowStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        PrimaryRatingWindow item = PrimaryRatingWindows.newPrimaryRatingWindow("code-724", "name-169");
        try {
            item.moveTo(PrimaryRatingWindowStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryRatingWindowStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PrimaryRatingWindow item = PrimaryRatingWindows.newPrimaryRatingWindow("code-724", "name-169");
        item.setStatus(PrimaryRatingWindowStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryRatingWindowStatus.NEW), "move");
    }
}
