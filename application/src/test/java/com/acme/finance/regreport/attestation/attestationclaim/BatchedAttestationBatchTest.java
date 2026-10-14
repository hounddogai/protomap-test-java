package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedAttestationBatchTest {
    @Test
    void startsInPlanned() {
        BatchedAttestationBatch item = BatchedAttestationBatches.newBatchedAttestationBatch("code-668", "name-830");
        assertEquals(BatchedAttestationBatchStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        BatchedAttestationBatch item = BatchedAttestationBatches.newBatchedAttestationBatch("code-668", "name-830");
        try {
            item.moveTo(BatchedAttestationBatchStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedAttestationBatchStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        BatchedAttestationBatch item = BatchedAttestationBatches.newBatchedAttestationBatch("code-668", "name-830");
        item.setStatus(BatchedAttestationBatchStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedAttestationBatchStatus.PLANNED), "move");
    }
}
