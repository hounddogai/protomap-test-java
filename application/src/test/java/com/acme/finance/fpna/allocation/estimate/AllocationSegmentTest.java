package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationSegmentTest {
    @Test
    void startsInRequested() {
        AllocationSegment item = AllocationSegments.newAllocationSegment("code-651", "name-662");
        assertEquals(AllocationSegmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        AllocationSegment item = AllocationSegments.newAllocationSegment("code-651", "name-662");
        try {
            item.moveTo(AllocationSegmentStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationSegmentStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AllocationSegment item = AllocationSegments.newAllocationSegment("code-651", "name-662");
        item.setStatus(AllocationSegmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationSegmentStatus.REQUESTED), "move");
    }
}
