package com.acme.finance.cashmgmt.cashposition.positionrule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCashPositionAdjustmentTest {
    @Test
    void startsInProposed() {
        BatchedCashPositionAdjustment item = BatchedCashPositionAdjustments.newBatchedCashPositionAdjustment("code-155", "label-555");
        assertEquals(BatchedCashPositionAdjustmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        BatchedCashPositionAdjustment item = BatchedCashPositionAdjustments.newBatchedCashPositionAdjustment("code-155", "label-555");
        try {
            item.moveTo(BatchedCashPositionAdjustmentStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedCashPositionAdjustmentStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        BatchedCashPositionAdjustment item = BatchedCashPositionAdjustments.newBatchedCashPositionAdjustment("code-155", "label-555");
        item.setStatus(BatchedCashPositionAdjustmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedCashPositionAdjustmentStatus.PROPOSED), "move");
    }
}
