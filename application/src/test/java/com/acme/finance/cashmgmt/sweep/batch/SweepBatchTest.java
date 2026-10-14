package com.acme.finance.cashmgmt.sweep.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepBatchTest {
    @Test
    void startsInPlanned() {
        SweepBatch item = SweepBatches.newSweepBatch("code-781", "name-569");
        assertEquals(SweepBatchStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        SweepBatch item = SweepBatches.newSweepBatch("code-781", "name-569");
        try {
            item.moveTo(SweepBatchStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepBatchStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SweepBatch item = SweepBatches.newSweepBatch("code-781", "name-569");
        item.setStatus(SweepBatchStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepBatchStatus.PLANNED), "move");
    }
}
