package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveForecastBatchTest {
    @Test
    void startsInProposed() {
        AdaptiveForecastBatch item = AdaptiveForecastBatches.newAdaptiveForecastBatch("code-83", "name-862");
        assertEquals(AdaptiveForecastBatchStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        AdaptiveForecastBatch item = AdaptiveForecastBatches.newAdaptiveForecastBatch("code-83", "name-862");
        try {
            item.moveTo(AdaptiveForecastBatchStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveForecastBatchStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AdaptiveForecastBatch item = AdaptiveForecastBatches.newAdaptiveForecastBatch("code-83", "name-862");
        item.setStatus(AdaptiveForecastBatchStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveForecastBatchStatus.PROPOSED), "move");
    }
}
