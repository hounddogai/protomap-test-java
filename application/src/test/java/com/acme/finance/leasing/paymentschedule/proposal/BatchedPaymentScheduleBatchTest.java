package com.acme.finance.leasing.paymentschedule.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPaymentScheduleBatchTest {
    @Test
    void startsInNew() {
        BatchedPaymentScheduleBatch item = BatchedPaymentScheduleBatches.newBatchedPaymentScheduleBatch("code-623", "name-591");
        assertEquals(BatchedPaymentScheduleBatchStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        BatchedPaymentScheduleBatch item = BatchedPaymentScheduleBatches.newBatchedPaymentScheduleBatch("code-623", "name-591");
        try {
            item.moveTo(BatchedPaymentScheduleBatchStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedPaymentScheduleBatchStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        BatchedPaymentScheduleBatch item = BatchedPaymentScheduleBatches.newBatchedPaymentScheduleBatch("code-623", "name-591");
        item.setStatus(BatchedPaymentScheduleBatchStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedPaymentScheduleBatchStatus.NEW), "move");
    }
}
