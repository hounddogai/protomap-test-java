package com.acme.finance.closeops.reconciliation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedReconciliationSnapshotTest {
    @Test
    void startsInRequested() {
        BatchedReconciliationSnapshot item = BatchedReconciliationSnapshots.newBatchedReconciliationSnapshot("code-809", "name-387");
        assertEquals(BatchedReconciliationSnapshotStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        BatchedReconciliationSnapshot item = BatchedReconciliationSnapshots.newBatchedReconciliationSnapshot("code-809", "name-387");
        try {
            item.moveTo(BatchedReconciliationSnapshotStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedReconciliationSnapshotStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BatchedReconciliationSnapshot item = BatchedReconciliationSnapshots.newBatchedReconciliationSnapshot("code-809", "name-387");
        item.setStatus(BatchedReconciliationSnapshotStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedReconciliationSnapshotStatus.REQUESTED), "move");
    }
}
