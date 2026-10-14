package com.acme.finance.fpna.allocation.allocationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationDigestTest {
    @Test
    void startsInPlanned() {
        AllocationDigest item = AllocationDigests.newAllocationDigest("code-423", "title-892");
        assertEquals(AllocationDigestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        AllocationDigest item = AllocationDigests.newAllocationDigest("code-423", "title-892");
        try {
            item.moveTo(AllocationDigestStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationDigestStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AllocationDigest item = AllocationDigests.newAllocationDigest("code-423", "title-892");
        item.setStatus(AllocationDigestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationDigestStatus.PLANNED), "move");
    }
}
