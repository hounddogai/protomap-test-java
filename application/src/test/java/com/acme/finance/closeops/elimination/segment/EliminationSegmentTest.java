package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationSegmentTest {
    @Test
    void startsInProposed() {
        EliminationSegment item = EliminationSegments.newEliminationSegment("code-217", "title-262");
        assertEquals(EliminationSegmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        EliminationSegment item = EliminationSegments.newEliminationSegment("code-217", "title-262");
        try {
            item.moveTo(EliminationSegmentStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationSegmentStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        EliminationSegment item = EliminationSegments.newEliminationSegment("code-217", "title-262");
        item.setStatus(EliminationSegmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationSegmentStatus.PROPOSED), "move");
    }
}
