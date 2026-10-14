package com.acme.finance.investor.allocation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationDigestTest {
    @Test
    void startsInNew() {
        AllocationDigest item = AllocationDigests.newAllocationDigest("code-37", "label-826");
        assertEquals(AllocationDigestStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        AllocationDigest item = AllocationDigests.newAllocationDigest("code-37", "label-826");
        try {
            item.moveTo(AllocationDigestStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationDigestStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AllocationDigest item = AllocationDigests.newAllocationDigest("code-37", "label-826");
        item.setStatus(AllocationDigestStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationDigestStatus.NEW), "move");
    }
}
