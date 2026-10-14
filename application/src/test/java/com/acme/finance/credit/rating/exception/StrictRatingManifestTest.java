package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictRatingManifestTest {
    @Test
    void startsInDraft() {
        StrictRatingManifest item = StrictRatingManifests.newStrictRatingManifest("code-2", "title-966");
        assertEquals(StrictRatingManifestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        StrictRatingManifest item = StrictRatingManifests.newStrictRatingManifest("code-2", "title-966");
        try {
            item.moveTo(StrictRatingManifestStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictRatingManifestStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        StrictRatingManifest item = StrictRatingManifests.newStrictRatingManifest("code-2", "title-966");
        item.setStatus(StrictRatingManifestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictRatingManifestStatus.DRAFT), "move");
    }
}
