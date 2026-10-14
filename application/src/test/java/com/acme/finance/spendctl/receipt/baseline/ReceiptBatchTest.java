package com.acme.finance.spendctl.receipt.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptBatchTest {
    @Test
    void startsInRequested() {
        ReceiptBatch item = ReceiptBatches.newReceiptBatch("code-355", "title-360");
        assertEquals(ReceiptBatchStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        ReceiptBatch item = ReceiptBatches.newReceiptBatch("code-355", "title-360");
        try {
            item.moveTo(ReceiptBatchStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptBatchStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ReceiptBatch item = ReceiptBatches.newReceiptBatch("code-355", "title-360");
        item.setStatus(ReceiptBatchStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptBatchStatus.REQUESTED), "move");
    }
}
