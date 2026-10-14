package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualRatingWindowTest {
    @Test
    void startsInDraft() {
        ManualRatingWindow item = ManualRatingWindows.newManualRatingWindow("code-477", "label-878");
        assertEquals(ManualRatingWindowStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        ManualRatingWindow item = ManualRatingWindows.newManualRatingWindow("code-477", "label-878");
        try {
            item.moveTo(ManualRatingWindowStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualRatingWindowStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ManualRatingWindow item = ManualRatingWindows.newManualRatingWindow("code-477", "label-878");
        item.setStatus(ManualRatingWindowStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualRatingWindowStatus.DRAFT), "move");
    }
}
