package com.acme.finance.closeops.elimination.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedEliminationCheckpointTest {
    @Test
    void startsInCreated() {
        CappedEliminationCheckpoint item = CappedEliminationCheckpoints.newCappedEliminationCheckpoint("code-517", "label-722");
        assertEquals(CappedEliminationCheckpointStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        CappedEliminationCheckpoint item = CappedEliminationCheckpoints.newCappedEliminationCheckpoint("code-517", "label-722");
        try {
            item.moveTo(CappedEliminationCheckpointStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedEliminationCheckpointStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CappedEliminationCheckpoint item = CappedEliminationCheckpoints.newCappedEliminationCheckpoint("code-517", "label-722");
        item.setStatus(CappedEliminationCheckpointStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedEliminationCheckpointStatus.CREATED), "move");
    }
}
