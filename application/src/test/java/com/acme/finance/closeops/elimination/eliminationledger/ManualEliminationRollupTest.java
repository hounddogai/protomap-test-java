package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualEliminationRollupTest {
    @Test
    void startsInOpen() {
        ManualEliminationRollup item = ManualEliminationRollups.newManualEliminationRollup("code-748", "name-481");
        assertEquals(ManualEliminationRollupStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        ManualEliminationRollup item = ManualEliminationRollups.newManualEliminationRollup("code-748", "name-481");
        try {
            item.moveTo(ManualEliminationRollupStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualEliminationRollupStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ManualEliminationRollup item = ManualEliminationRollups.newManualEliminationRollup("code-748", "name-481");
        item.setStatus(ManualEliminationRollupStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualEliminationRollupStatus.OPEN), "move");
    }
}
