package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCashPositionOverrideTest {
    @Test
    void startsInIdle() {
        BatchedCashPositionOverride item = BatchedCashPositionOverrides.newBatchedCashPositionOverride("code-483", "label-730");
        assertEquals(BatchedCashPositionOverrideStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        BatchedCashPositionOverride item = BatchedCashPositionOverrides.newBatchedCashPositionOverride("code-483", "label-730");
        try {
            item.moveTo(BatchedCashPositionOverrideStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedCashPositionOverrideStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        BatchedCashPositionOverride item = BatchedCashPositionOverrides.newBatchedCashPositionOverride("code-483", "label-730");
        item.setStatus(BatchedCashPositionOverrideStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedCashPositionOverrideStatus.IDLE), "move");
    }
}
