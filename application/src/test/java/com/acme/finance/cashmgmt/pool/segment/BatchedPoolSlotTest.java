package com.acme.finance.cashmgmt.pool.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPoolSlotTest {
    @Test
    void startsInCreated() {
        BatchedPoolSlot item = BatchedPoolSlots.newBatchedPoolSlot("code-605", "label-86");
        assertEquals(BatchedPoolSlotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        BatchedPoolSlot item = BatchedPoolSlots.newBatchedPoolSlot("code-605", "label-86");
        try {
            item.moveTo(BatchedPoolSlotStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedPoolSlotStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        BatchedPoolSlot item = BatchedPoolSlots.newBatchedPoolSlot("code-605", "label-86");
        item.setStatus(BatchedPoolSlotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedPoolSlotStatus.CREATED), "move");
    }
}
