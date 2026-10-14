package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationCheckpointTest {
    @Test
    void startsInNew() {
        ReconciliationCheckpoint item = ReconciliationCheckpoints.newReconciliationCheckpoint("code-262", "name-452");
        assertEquals(ReconciliationCheckpointStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        ReconciliationCheckpoint item = ReconciliationCheckpoints.newReconciliationCheckpoint("code-262", "name-452");
        try {
            item.moveTo(ReconciliationCheckpointStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationCheckpointStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ReconciliationCheckpoint item = ReconciliationCheckpoints.newReconciliationCheckpoint("code-262", "name-452");
        item.setStatus(ReconciliationCheckpointStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationCheckpointStatus.NEW), "move");
    }
}
