package com.acme.finance.cashmgmt.forecast.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastCheckpointTest {
    @Test
    void startsInPlanned() {
        ForecastCheckpoint item = ForecastCheckpoints.newForecastCheckpoint("code-197", "title-541");
        assertEquals(ForecastCheckpointStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        ForecastCheckpoint item = ForecastCheckpoints.newForecastCheckpoint("code-197", "title-541");
        try {
            item.moveTo(ForecastCheckpointStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastCheckpointStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ForecastCheckpoint item = ForecastCheckpoints.newForecastCheckpoint("code-197", "title-541");
        item.setStatus(ForecastCheckpointStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastCheckpointStatus.PLANNED), "move");
    }
}
