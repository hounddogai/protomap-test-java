package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationBatchTest {
    @Test
    void startsInRequested() {
        AllocationBatch item = AllocationBatches.newAllocationBatch("code-257", "name-824");
        assertEquals(AllocationBatchStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        AllocationBatch item = AllocationBatches.newAllocationBatch("code-257", "name-824");
        try {
            item.moveTo(AllocationBatchStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationBatchStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AllocationBatch item = AllocationBatches.newAllocationBatch("code-257", "name-824");
        item.setStatus(AllocationBatchStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationBatchStatus.REQUESTED), "move");
    }
}
