package com.acme.finance.closeops.reconciliation.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationSnapshotTest {
    @Test
    void startsInIdle() {
        ReconciliationSnapshot item = ReconciliationSnapshots.newReconciliationSnapshot("code-303", "name-350");
        assertEquals(ReconciliationSnapshotStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ReconciliationSnapshot item = ReconciliationSnapshots.newReconciliationSnapshot("code-303", "name-350");
        try {
            item.moveTo(ReconciliationSnapshotStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationSnapshotStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ReconciliationSnapshot item = ReconciliationSnapshots.newReconciliationSnapshot("code-303", "name-350");
        item.setStatus(ReconciliationSnapshotStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationSnapshotStatus.IDLE), "move");
    }
}
