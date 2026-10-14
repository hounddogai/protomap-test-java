package com.acme.finance.cashmgmt.pool.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolBatchTest {
    @Test
    void startsInOpen() {
        PoolBatch item = PoolBatches.newPoolBatch("code-870", "label-275");
        assertEquals(PoolBatchStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        PoolBatch item = PoolBatches.newPoolBatch("code-870", "label-275");
        try {
            item.moveTo(PoolBatchStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolBatchStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PoolBatch item = PoolBatches.newPoolBatch("code-870", "label-275");
        item.setStatus(PoolBatchStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolBatchStatus.OPEN), "move");
    }
}
