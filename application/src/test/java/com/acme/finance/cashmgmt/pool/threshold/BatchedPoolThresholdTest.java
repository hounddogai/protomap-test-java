package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPoolThresholdTest {
    @Test
    void startsInProposed() {
        BatchedPoolThreshold item = BatchedPoolThresholds.newBatchedPoolThreshold("code-360", "name-950");
        assertEquals(BatchedPoolThresholdStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        BatchedPoolThreshold item = BatchedPoolThresholds.newBatchedPoolThreshold("code-360", "name-950");
        try {
            item.moveTo(BatchedPoolThresholdStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedPoolThresholdStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        BatchedPoolThreshold item = BatchedPoolThresholds.newBatchedPoolThreshold("code-360", "name-950");
        item.setStatus(BatchedPoolThresholdStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedPoolThresholdStatus.PROPOSED), "move");
    }
}
