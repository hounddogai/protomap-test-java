package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingRemeasurementCheckpointTest {
    @Test
    void startsInRequested() {
        RollingRemeasurementCheckpoint item = RollingRemeasurementCheckpoints.newRollingRemeasurementCheckpoint("code-813", "title-324");
        assertEquals(RollingRemeasurementCheckpointStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        RollingRemeasurementCheckpoint item = RollingRemeasurementCheckpoints.newRollingRemeasurementCheckpoint("code-813", "title-324");
        try {
            item.moveTo(RollingRemeasurementCheckpointStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingRemeasurementCheckpointStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RollingRemeasurementCheckpoint item = RollingRemeasurementCheckpoints.newRollingRemeasurementCheckpoint("code-813", "title-324");
        item.setStatus(RollingRemeasurementCheckpointStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingRemeasurementCheckpointStatus.REQUESTED), "move");
    }
}
