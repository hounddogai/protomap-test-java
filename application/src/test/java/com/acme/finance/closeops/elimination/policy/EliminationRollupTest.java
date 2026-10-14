package com.acme.finance.closeops.elimination.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationRollupTest {
    @Test
    void startsInPlanned() {
        EliminationRollup item = EliminationRollups.newEliminationRollup("code-29", "name-264");
        assertEquals(EliminationRollupStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        EliminationRollup item = EliminationRollups.newEliminationRollup("code-29", "name-264");
        try {
            item.moveTo(EliminationRollupStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationRollupStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        EliminationRollup item = EliminationRollups.newEliminationRollup("code-29", "name-264");
        item.setStatus(EliminationRollupStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationRollupStatus.PLANNED), "move");
    }
}
