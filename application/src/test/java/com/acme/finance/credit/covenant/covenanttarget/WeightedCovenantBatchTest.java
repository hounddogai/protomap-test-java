package com.acme.finance.credit.covenant.covenanttarget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedCovenantBatchTest {
    @Test
    void startsInNew() {
        WeightedCovenantBatch item = WeightedCovenantBatches.newWeightedCovenantBatch("code-614", "name-458");
        assertEquals(WeightedCovenantBatchStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        WeightedCovenantBatch item = WeightedCovenantBatches.newWeightedCovenantBatch("code-614", "name-458");
        try {
            item.moveTo(WeightedCovenantBatchStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedCovenantBatchStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WeightedCovenantBatch item = WeightedCovenantBatches.newWeightedCovenantBatch("code-614", "name-458");
        item.setStatus(WeightedCovenantBatchStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedCovenantBatchStatus.NEW), "move");
    }
}
