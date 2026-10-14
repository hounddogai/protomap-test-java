package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedAllocationSnapshotTest {
    @Test
    void startsInDraft() {
        BatchedAllocationSnapshot item = BatchedAllocationSnapshots.newBatchedAllocationSnapshot("code-126", "title-103");
        assertEquals(BatchedAllocationSnapshotStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        BatchedAllocationSnapshot item = BatchedAllocationSnapshots.newBatchedAllocationSnapshot("code-126", "title-103");
        try {
            item.moveTo(BatchedAllocationSnapshotStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedAllocationSnapshotStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        BatchedAllocationSnapshot item = BatchedAllocationSnapshots.newBatchedAllocationSnapshot("code-126", "title-103");
        item.setStatus(BatchedAllocationSnapshotStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedAllocationSnapshotStatus.DRAFT), "move");
    }
}
