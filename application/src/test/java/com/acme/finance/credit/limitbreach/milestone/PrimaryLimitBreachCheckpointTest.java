package com.acme.finance.credit.limitbreach.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryLimitBreachCheckpointTest {
    @Test
    void startsInIdle() {
        PrimaryLimitBreachCheckpoint item = PrimaryLimitBreachCheckpoints.newPrimaryLimitBreachCheckpoint("code-755", "label-705");
        assertEquals(PrimaryLimitBreachCheckpointStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        PrimaryLimitBreachCheckpoint item = PrimaryLimitBreachCheckpoints.newPrimaryLimitBreachCheckpoint("code-755", "label-705");
        try {
            item.moveTo(PrimaryLimitBreachCheckpointStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryLimitBreachCheckpointStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PrimaryLimitBreachCheckpoint item = PrimaryLimitBreachCheckpoints.newPrimaryLimitBreachCheckpoint("code-755", "label-705");
        item.setStatus(PrimaryLimitBreachCheckpointStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryLimitBreachCheckpointStatus.IDLE), "move");
    }
}
