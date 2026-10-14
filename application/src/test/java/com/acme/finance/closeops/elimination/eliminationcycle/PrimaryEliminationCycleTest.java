package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryEliminationCycleTest {
    @Test
    void startsInIdle() {
        PrimaryEliminationCycle item = PrimaryEliminationCycles.newPrimaryEliminationCycle("code-943", "label-853");
        assertEquals(PrimaryEliminationCycleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        PrimaryEliminationCycle item = PrimaryEliminationCycles.newPrimaryEliminationCycle("code-943", "label-853");
        try {
            item.moveTo(PrimaryEliminationCycleStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryEliminationCycleStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PrimaryEliminationCycle item = PrimaryEliminationCycles.newPrimaryEliminationCycle("code-943", "label-853");
        item.setStatus(PrimaryEliminationCycleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryEliminationCycleStatus.IDLE), "move");
    }
}
