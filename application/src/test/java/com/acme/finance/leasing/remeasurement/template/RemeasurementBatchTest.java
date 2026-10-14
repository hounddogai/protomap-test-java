package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementBatchTest {
    @Test
    void startsInNew() {
        RemeasurementBatch item = RemeasurementBatches.newRemeasurementBatch("code-193", "name-244");
        assertEquals(RemeasurementBatchStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        RemeasurementBatch item = RemeasurementBatches.newRemeasurementBatch("code-193", "name-244");
        try {
            item.moveTo(RemeasurementBatchStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementBatchStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RemeasurementBatch item = RemeasurementBatches.newRemeasurementBatch("code-193", "name-244");
        item.setStatus(RemeasurementBatchStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementBatchStatus.NEW), "move");
    }
}
