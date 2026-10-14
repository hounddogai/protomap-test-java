package com.acme.finance.cashmgmt.forecast.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedForecastCheckpointTest {
    @Test
    void startsInNew() {
        WeightedForecastCheckpoint item = WeightedForecastCheckpoints.newWeightedForecastCheckpoint("code-193", "label-339");
        assertEquals(WeightedForecastCheckpointStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        WeightedForecastCheckpoint item = WeightedForecastCheckpoints.newWeightedForecastCheckpoint("code-193", "label-339");
        try {
            item.moveTo(WeightedForecastCheckpointStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedForecastCheckpointStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WeightedForecastCheckpoint item = WeightedForecastCheckpoints.newWeightedForecastCheckpoint("code-193", "label-339");
        item.setStatus(WeightedForecastCheckpointStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedForecastCheckpointStatus.NEW), "move");
    }
}
