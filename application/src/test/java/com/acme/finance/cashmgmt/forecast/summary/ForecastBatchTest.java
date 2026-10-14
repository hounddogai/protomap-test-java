package com.acme.finance.cashmgmt.forecast.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastBatchTest {
    @Test
    void startsInDraft() {
        ForecastBatch item = ForecastBatches.newForecastBatch("code-252", "label-532");
        assertEquals(ForecastBatchStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        ForecastBatch item = ForecastBatches.newForecastBatch("code-252", "label-532");
        try {
            item.moveTo(ForecastBatchStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastBatchStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ForecastBatch item = ForecastBatches.newForecastBatch("code-252", "label-532");
        item.setStatus(ForecastBatchStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastBatchStatus.DRAFT), "move");
    }
}
