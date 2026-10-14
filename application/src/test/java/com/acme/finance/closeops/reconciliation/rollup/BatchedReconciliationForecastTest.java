package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedReconciliationForecastTest {
    @Test
    void startsInIdle() {
        BatchedReconciliationForecast item = BatchedReconciliationForecasts.newBatchedReconciliationForecast("code-688", "label-779");
        assertEquals(BatchedReconciliationForecastStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        BatchedReconciliationForecast item = BatchedReconciliationForecasts.newBatchedReconciliationForecast("code-688", "label-779");
        try {
            item.moveTo(BatchedReconciliationForecastStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedReconciliationForecastStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        BatchedReconciliationForecast item = BatchedReconciliationForecasts.newBatchedReconciliationForecast("code-688", "label-779");
        item.setStatus(BatchedReconciliationForecastStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedReconciliationForecastStatus.IDLE), "move");
    }
}
