package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedAllocationGroupTest {
    @Test
    void startsInPlanned() {
        BatchedAllocationGroup item = BatchedAllocationGroups.newBatchedAllocationGroup("code-900", "label-492");
        assertEquals(BatchedAllocationGroupStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        BatchedAllocationGroup item = BatchedAllocationGroups.newBatchedAllocationGroup("code-900", "label-492");
        try {
            item.moveTo(BatchedAllocationGroupStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedAllocationGroupStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        BatchedAllocationGroup item = BatchedAllocationGroups.newBatchedAllocationGroup("code-900", "label-492");
        item.setStatus(BatchedAllocationGroupStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedAllocationGroupStatus.PLANNED), "move");
    }
}
