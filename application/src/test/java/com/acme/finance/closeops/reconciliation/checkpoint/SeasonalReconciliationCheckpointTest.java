package com.acme.finance.closeops.reconciliation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalReconciliationCheckpointTest {
    @Test
    void startsInOpen() {
        SeasonalReconciliationCheckpoint item = SeasonalReconciliationCheckpoints.newSeasonalReconciliationCheckpoint("code-699", "name-696");
        assertEquals(SeasonalReconciliationCheckpointStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        SeasonalReconciliationCheckpoint item = SeasonalReconciliationCheckpoints.newSeasonalReconciliationCheckpoint("code-699", "name-696");
        try {
            item.moveTo(SeasonalReconciliationCheckpointStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalReconciliationCheckpointStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        SeasonalReconciliationCheckpoint item = SeasonalReconciliationCheckpoints.newSeasonalReconciliationCheckpoint("code-699", "name-696");
        item.setStatus(SeasonalReconciliationCheckpointStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalReconciliationCheckpointStatus.OPEN), "move");
    }
}
