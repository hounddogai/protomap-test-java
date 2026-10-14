package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingBatchTest {
    @Test
    void startsInNew() {
        RatingBatch item = RatingBatches.newRatingBatch("code-165", "label-776");
        assertEquals(RatingBatchStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        RatingBatch item = RatingBatches.newRatingBatch("code-165", "label-776");
        try {
            item.moveTo(RatingBatchStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingBatchStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RatingBatch item = RatingBatches.newRatingBatch("code-165", "label-776");
        item.setStatus(RatingBatchStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingBatchStatus.NEW), "move");
    }
}
