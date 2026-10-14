package com.acme.finance.credit.rating.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingSnapshotTest {
    @Test
    void startsInOpen() {
        RatingSnapshot item = RatingSnapshots.newRatingSnapshot("code-718", "name-105");
        assertEquals(RatingSnapshotStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        RatingSnapshot item = RatingSnapshots.newRatingSnapshot("code-718", "name-105");
        try {
            item.moveTo(RatingSnapshotStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingSnapshotStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RatingSnapshot item = RatingSnapshots.newRatingSnapshot("code-718", "name-105");
        item.setStatus(RatingSnapshotStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingSnapshotStatus.OPEN), "move");
    }
}
