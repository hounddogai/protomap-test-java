package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedForecastBatchTest {
    @Test
    void startsInDraft() {
        WeightedForecastBatch item = WeightedForecastBatches.newWeightedForecastBatch("code-162", "title-621");
        assertEquals(WeightedForecastBatchStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        WeightedForecastBatch item = WeightedForecastBatches.newWeightedForecastBatch("code-162", "title-621");
        try {
            item.moveTo(WeightedForecastBatchStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedForecastBatchStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WeightedForecastBatch item = WeightedForecastBatches.newWeightedForecastBatch("code-162", "title-621");
        item.setStatus(WeightedForecastBatchStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedForecastBatchStatus.DRAFT), "move");
    }
}
