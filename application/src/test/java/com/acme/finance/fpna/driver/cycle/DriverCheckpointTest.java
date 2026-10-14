package com.acme.finance.fpna.driver.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverCheckpointTest {
    @Test
    void startsInIdle() {
        DriverCheckpoint item = DriverCheckpoints.newDriverCheckpoint("code-748", "name-6");
        assertEquals(DriverCheckpointStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        DriverCheckpoint item = DriverCheckpoints.newDriverCheckpoint("code-748", "name-6");
        try {
            item.moveTo(DriverCheckpointStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverCheckpointStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        DriverCheckpoint item = DriverCheckpoints.newDriverCheckpoint("code-748", "name-6");
        item.setStatus(DriverCheckpointStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverCheckpointStatus.IDLE), "move");
    }
}
