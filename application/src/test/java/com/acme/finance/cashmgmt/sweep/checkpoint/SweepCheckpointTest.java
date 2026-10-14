package com.acme.finance.cashmgmt.sweep.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepCheckpointTest {
    @Test
    void startsInIdle() {
        SweepCheckpoint item = SweepCheckpoints.newSweepCheckpoint("code-493", "title-89");
        assertEquals(SweepCheckpointStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        SweepCheckpoint item = SweepCheckpoints.newSweepCheckpoint("code-493", "title-89");
        try {
            item.moveTo(SweepCheckpointStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepCheckpointStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SweepCheckpoint item = SweepCheckpoints.newSweepCheckpoint("code-493", "title-89");
        item.setStatus(SweepCheckpointStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepCheckpointStatus.IDLE), "move");
    }
}
