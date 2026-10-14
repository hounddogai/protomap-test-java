package com.acme.finance.spendctl.receipt.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingReceiptBatchTest {
    @Test
    void startsInPlanned() {
        PendingReceiptBatch item = PendingReceiptBatches.newPendingReceiptBatch("code-712", "name-664");
        assertEquals(PendingReceiptBatchStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        PendingReceiptBatch item = PendingReceiptBatches.newPendingReceiptBatch("code-712", "name-664");
        try {
            item.moveTo(PendingReceiptBatchStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingReceiptBatchStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PendingReceiptBatch item = PendingReceiptBatches.newPendingReceiptBatch("code-712", "name-664");
        item.setStatus(PendingReceiptBatchStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingReceiptBatchStatus.PLANNED), "move");
    }
}
