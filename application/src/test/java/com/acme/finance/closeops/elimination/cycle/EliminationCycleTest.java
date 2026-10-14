package com.acme.finance.closeops.elimination.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationCycleTest {
    @Test
    void startsInPlanned() {
        EliminationCycle item = EliminationCycles.newEliminationCycle("code-316", "label-366");
        assertEquals(EliminationCycleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        EliminationCycle item = EliminationCycles.newEliminationCycle("code-316", "label-366");
        try {
            item.moveTo(EliminationCycleStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationCycleStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        EliminationCycle item = EliminationCycles.newEliminationCycle("code-316", "label-366");
        item.setStatus(EliminationCycleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationCycleStatus.PLANNED), "move");
    }
}
