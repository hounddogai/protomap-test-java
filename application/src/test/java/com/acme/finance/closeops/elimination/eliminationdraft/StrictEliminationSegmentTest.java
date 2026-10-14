package com.acme.finance.closeops.elimination.eliminationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictEliminationSegmentTest {
    @Test
    void startsInRequested() {
        StrictEliminationSegment item = StrictEliminationSegments.newStrictEliminationSegment("code-86", "title-870");
        assertEquals(StrictEliminationSegmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        StrictEliminationSegment item = StrictEliminationSegments.newStrictEliminationSegment("code-86", "title-870");
        try {
            item.moveTo(StrictEliminationSegmentStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictEliminationSegmentStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        StrictEliminationSegment item = StrictEliminationSegments.newStrictEliminationSegment("code-86", "title-870");
        item.setStatus(StrictEliminationSegmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictEliminationSegmentStatus.REQUESTED), "move");
    }
}
