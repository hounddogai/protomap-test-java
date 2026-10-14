package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedTaxLotMetricTest {
    @Test
    void startsInPlanned() {
        BatchedTaxLotMetric item = BatchedTaxLotMetrics.newBatchedTaxLotMetric("code-311", "label-369");
        assertEquals(BatchedTaxLotMetricStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        BatchedTaxLotMetric item = BatchedTaxLotMetrics.newBatchedTaxLotMetric("code-311", "label-369");
        try {
            item.moveTo(BatchedTaxLotMetricStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedTaxLotMetricStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        BatchedTaxLotMetric item = BatchedTaxLotMetrics.newBatchedTaxLotMetric("code-311", "label-369");
        item.setStatus(BatchedTaxLotMetricStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedTaxLotMetricStatus.PLANNED), "move");
    }
}
