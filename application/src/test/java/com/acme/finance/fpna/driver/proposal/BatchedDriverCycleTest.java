package com.acme.finance.fpna.driver.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedDriverCycleTest {
    @Test
    void startsInProposed() {
        BatchedDriverCycle item = BatchedDriverCycles.newBatchedDriverCycle("code-664", "title-34");
        assertEquals(BatchedDriverCycleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        BatchedDriverCycle item = BatchedDriverCycles.newBatchedDriverCycle("code-664", "title-34");
        try {
            item.moveTo(BatchedDriverCycleStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedDriverCycleStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        BatchedDriverCycle item = BatchedDriverCycles.newBatchedDriverCycle("code-664", "title-34");
        item.setStatus(BatchedDriverCycleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedDriverCycleStatus.PROPOSED), "move");
    }
}
