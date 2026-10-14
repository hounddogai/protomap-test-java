package com.acme.finance.leasing.remeasurement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedRemeasurementBatchTest {
    @Test
    void startsInNew() {
        WeightedRemeasurementBatch item = WeightedRemeasurementBatches.newWeightedRemeasurementBatch("code-235", "title-989");
        assertEquals(WeightedRemeasurementBatchStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        WeightedRemeasurementBatch item = WeightedRemeasurementBatches.newWeightedRemeasurementBatch("code-235", "title-989");
        try {
            item.moveTo(WeightedRemeasurementBatchStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedRemeasurementBatchStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WeightedRemeasurementBatch item = WeightedRemeasurementBatches.newWeightedRemeasurementBatch("code-235", "title-989");
        item.setStatus(WeightedRemeasurementBatchStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedRemeasurementBatchStatus.NEW), "move");
    }
}
