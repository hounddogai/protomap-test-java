package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedBillingCheckpointTest {
    @Test
    void startsInNew() {
        BatchedBillingCheckpoint item = BatchedBillingCheckpoints.newBatchedBillingCheckpoint("code-216", "name-125");
        assertEquals(BatchedBillingCheckpointStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        BatchedBillingCheckpoint item = BatchedBillingCheckpoints.newBatchedBillingCheckpoint("code-216", "name-125");
        try {
            item.moveTo(BatchedBillingCheckpointStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedBillingCheckpointStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        BatchedBillingCheckpoint item = BatchedBillingCheckpoints.newBatchedBillingCheckpoint("code-216", "name-125");
        item.setStatus(BatchedBillingCheckpointStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedBillingCheckpointStatus.NEW), "move");
    }
}
