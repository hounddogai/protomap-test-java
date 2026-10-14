package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnCheckpointTest {
    @Test
    void startsInIdle() {
        StatutoryReturnCheckpoint item = StatutoryReturnCheckpoints.newStatutoryReturnCheckpoint("code-277", "name-875");
        assertEquals(StatutoryReturnCheckpointStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        StatutoryReturnCheckpoint item = StatutoryReturnCheckpoints.newStatutoryReturnCheckpoint("code-277", "name-875");
        try {
            item.moveTo(StatutoryReturnCheckpointStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnCheckpointStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        StatutoryReturnCheckpoint item = StatutoryReturnCheckpoints.newStatutoryReturnCheckpoint("code-277", "name-875");
        item.setStatus(StatutoryReturnCheckpointStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnCheckpointStatus.IDLE), "move");
    }
}
