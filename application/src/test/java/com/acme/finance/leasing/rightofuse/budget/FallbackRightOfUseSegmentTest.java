package com.acme.finance.leasing.rightofuse.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackRightOfUseSegmentTest {
    @Test
    void startsInProposed() {
        FallbackRightOfUseSegment item = FallbackRightOfUseSegments.newFallbackRightOfUseSegment("code-43", "name-388");
        assertEquals(FallbackRightOfUseSegmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FallbackRightOfUseSegment item = FallbackRightOfUseSegments.newFallbackRightOfUseSegment("code-43", "name-388");
        try {
            item.moveTo(FallbackRightOfUseSegmentStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackRightOfUseSegmentStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FallbackRightOfUseSegment item = FallbackRightOfUseSegments.newFallbackRightOfUseSegment("code-43", "name-388");
        item.setStatus(FallbackRightOfUseSegmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackRightOfUseSegmentStatus.PROPOSED), "move");
    }
}
