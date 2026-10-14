package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedForecastBatchTest {
    @Test
    void startsInProposed() {
        CappedForecastBatch item = CappedForecastBatches.newCappedForecastBatch("code-201", "name-464");
        assertEquals(CappedForecastBatchStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        CappedForecastBatch item = CappedForecastBatches.newCappedForecastBatch("code-201", "name-464");
        try {
            item.moveTo(CappedForecastBatchStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedForecastBatchStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CappedForecastBatch item = CappedForecastBatches.newCappedForecastBatch("code-201", "name-464");
        item.setStatus(CappedForecastBatchStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedForecastBatchStatus.PROPOSED), "move");
    }
}
