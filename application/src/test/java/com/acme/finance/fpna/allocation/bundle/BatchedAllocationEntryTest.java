package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedAllocationEntryTest {
    @Test
    void startsInDraft() {
        BatchedAllocationEntry item = BatchedAllocationEntries.newBatchedAllocationEntry("code-937", "title-173");
        assertEquals(BatchedAllocationEntryStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        BatchedAllocationEntry item = BatchedAllocationEntries.newBatchedAllocationEntry("code-937", "title-173");
        try {
            item.moveTo(BatchedAllocationEntryStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedAllocationEntryStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        BatchedAllocationEntry item = BatchedAllocationEntries.newBatchedAllocationEntry("code-937", "title-173");
        item.setStatus(BatchedAllocationEntryStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedAllocationEntryStatus.DRAFT), "move");
    }
}
