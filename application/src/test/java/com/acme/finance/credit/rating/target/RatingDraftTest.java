package com.acme.finance.credit.rating.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingDraftTest {
    @Test
    void startsInPlanned() {
        RatingDraft item = RatingDrafts.newRatingDraft("code-287", "label-143");
        assertEquals(RatingDraftStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        RatingDraft item = RatingDrafts.newRatingDraft("code-287", "label-143");
        try {
            item.moveTo(RatingDraftStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingDraftStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RatingDraft item = RatingDrafts.newRatingDraft("code-287", "label-143");
        item.setStatus(RatingDraftStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingDraftStatus.PLANNED), "move");
    }
}
