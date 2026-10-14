package com.acme.finance.closeops.elimination.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationCheckpointTest {
    @Test
    void startsInOpen() {
        EliminationCheckpoint item = EliminationCheckpoints.newEliminationCheckpoint("code-640", "title-63");
        assertEquals(EliminationCheckpointStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        EliminationCheckpoint item = EliminationCheckpoints.newEliminationCheckpoint("code-640", "title-63");
        try {
            item.moveTo(EliminationCheckpointStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationCheckpointStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        EliminationCheckpoint item = EliminationCheckpoints.newEliminationCheckpoint("code-640", "title-63");
        item.setStatus(EliminationCheckpointStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationCheckpointStatus.OPEN), "move");
    }
}
