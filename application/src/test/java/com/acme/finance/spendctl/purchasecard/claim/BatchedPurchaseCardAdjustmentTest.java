package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPurchaseCardAdjustmentTest {
    @Test
    void startsInNew() {
        BatchedPurchaseCardAdjustment item = BatchedPurchaseCardAdjustments.newBatchedPurchaseCardAdjustment("code-139", "label-807");
        assertEquals(BatchedPurchaseCardAdjustmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        BatchedPurchaseCardAdjustment item = BatchedPurchaseCardAdjustments.newBatchedPurchaseCardAdjustment("code-139", "label-807");
        try {
            item.moveTo(BatchedPurchaseCardAdjustmentStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedPurchaseCardAdjustmentStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        BatchedPurchaseCardAdjustment item = BatchedPurchaseCardAdjustments.newBatchedPurchaseCardAdjustment("code-139", "label-807");
        item.setStatus(BatchedPurchaseCardAdjustmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedPurchaseCardAdjustmentStatus.NEW), "move");
    }
}
