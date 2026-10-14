package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPlanVersionSlotTest {
    @Test
    void startsInPlanned() {
        BatchedPlanVersionSlot item = BatchedPlanVersionSlots.newBatchedPlanVersionSlot("code-899", "name-172");
        assertEquals(BatchedPlanVersionSlotStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        BatchedPlanVersionSlot item = BatchedPlanVersionSlots.newBatchedPlanVersionSlot("code-899", "name-172");
        try {
            item.moveTo(BatchedPlanVersionSlotStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedPlanVersionSlotStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        BatchedPlanVersionSlot item = BatchedPlanVersionSlots.newBatchedPlanVersionSlot("code-899", "name-172");
        item.setStatus(BatchedPlanVersionSlotStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedPlanVersionSlotStatus.PLANNED), "move");
    }
}
