package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementCheckpointTest {
    @Test
    void startsInRequested() {
        RemeasurementCheckpoint item = RemeasurementCheckpoints.newRemeasurementCheckpoint("code-259", "title-620");
        assertEquals(RemeasurementCheckpointStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        RemeasurementCheckpoint item = RemeasurementCheckpoints.newRemeasurementCheckpoint("code-259", "title-620");
        try {
            item.moveTo(RemeasurementCheckpointStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementCheckpointStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RemeasurementCheckpoint item = RemeasurementCheckpoints.newRemeasurementCheckpoint("code-259", "title-620");
        item.setStatus(RemeasurementCheckpointStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementCheckpointStatus.REQUESTED), "move");
    }
}
