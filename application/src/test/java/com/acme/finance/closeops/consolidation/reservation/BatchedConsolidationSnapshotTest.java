package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedConsolidationSnapshotTest {
    @Test
    void startsInDraft() {
        BatchedConsolidationSnapshot item = BatchedConsolidationSnapshots.newBatchedConsolidationSnapshot("code-45", "label-523");
        assertEquals(BatchedConsolidationSnapshotStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        BatchedConsolidationSnapshot item = BatchedConsolidationSnapshots.newBatchedConsolidationSnapshot("code-45", "label-523");
        try {
            item.moveTo(BatchedConsolidationSnapshotStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedConsolidationSnapshotStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        BatchedConsolidationSnapshot item = BatchedConsolidationSnapshots.newBatchedConsolidationSnapshot("code-45", "label-523");
        item.setStatus(BatchedConsolidationSnapshotStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedConsolidationSnapshotStatus.DRAFT), "move");
    }
}
