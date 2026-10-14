package com.acme.finance.leasing.renewal.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalCheckpointTest {
    @Test
    void startsInIdle() {
        RenewalCheckpoint item = RenewalCheckpoints.newRenewalCheckpoint("code-88", "label-840");
        assertEquals(RenewalCheckpointStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        RenewalCheckpoint item = RenewalCheckpoints.newRenewalCheckpoint("code-88", "label-840");
        try {
            item.moveTo(RenewalCheckpointStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalCheckpointStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RenewalCheckpoint item = RenewalCheckpoints.newRenewalCheckpoint("code-88", "label-840");
        item.setStatus(RenewalCheckpointStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalCheckpointStatus.IDLE), "move");
    }
}
