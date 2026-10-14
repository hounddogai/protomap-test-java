package com.acme.finance.regreport.validation.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedValidationCheckpointTest {
    @Test
    void startsInNew() {
        BatchedValidationCheckpoint item = BatchedValidationCheckpoints.newBatchedValidationCheckpoint("code-139", "title-972");
        assertEquals(BatchedValidationCheckpointStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        BatchedValidationCheckpoint item = BatchedValidationCheckpoints.newBatchedValidationCheckpoint("code-139", "title-972");
        try {
            item.moveTo(BatchedValidationCheckpointStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedValidationCheckpointStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        BatchedValidationCheckpoint item = BatchedValidationCheckpoints.newBatchedValidationCheckpoint("code-139", "title-972");
        item.setStatus(BatchedValidationCheckpointStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedValidationCheckpointStatus.NEW), "move");
    }
}
