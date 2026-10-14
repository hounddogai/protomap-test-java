package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedRatingBatchTest {
    @Test
    void startsInRequested() {
        BatchedRatingBatch item = BatchedRatingBatches.newBatchedRatingBatch("code-772", "name-167");
        assertEquals(BatchedRatingBatchStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        BatchedRatingBatch item = BatchedRatingBatches.newBatchedRatingBatch("code-772", "name-167");
        try {
            item.moveTo(BatchedRatingBatchStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedRatingBatchStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BatchedRatingBatch item = BatchedRatingBatches.newBatchedRatingBatch("code-772", "name-167");
        item.setStatus(BatchedRatingBatchStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedRatingBatchStatus.REQUESTED), "move");
    }
}
