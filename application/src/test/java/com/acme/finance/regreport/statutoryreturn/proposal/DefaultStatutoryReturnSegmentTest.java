package com.acme.finance.regreport.statutoryreturn.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultStatutoryReturnSegmentTest {
    @Test
    void startsInProposed() {
        DefaultStatutoryReturnSegment item = DefaultStatutoryReturnSegments.newDefaultStatutoryReturnSegment("code-829", "title-873");
        assertEquals(DefaultStatutoryReturnSegmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        DefaultStatutoryReturnSegment item = DefaultStatutoryReturnSegments.newDefaultStatutoryReturnSegment("code-829", "title-873");
        try {
            item.moveTo(DefaultStatutoryReturnSegmentStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultStatutoryReturnSegmentStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        DefaultStatutoryReturnSegment item = DefaultStatutoryReturnSegments.newDefaultStatutoryReturnSegment("code-829", "title-873");
        item.setStatus(DefaultStatutoryReturnSegmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultStatutoryReturnSegmentStatus.PROPOSED), "move");
    }
}
