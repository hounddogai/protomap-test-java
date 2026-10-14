package com.acme.finance.investor.capitalcall.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCapitalCallReviewTest {
    @Test
    void startsInIdle() {
        BatchedCapitalCallReview item = BatchedCapitalCallReviews.newBatchedCapitalCallReview("code-191", "title-327");
        assertEquals(BatchedCapitalCallReviewStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        BatchedCapitalCallReview item = BatchedCapitalCallReviews.newBatchedCapitalCallReview("code-191", "title-327");
        try {
            item.moveTo(BatchedCapitalCallReviewStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedCapitalCallReviewStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        BatchedCapitalCallReview item = BatchedCapitalCallReviews.newBatchedCapitalCallReview("code-191", "title-327");
        item.setStatus(BatchedCapitalCallReviewStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedCapitalCallReviewStatus.IDLE), "move");
    }
}
