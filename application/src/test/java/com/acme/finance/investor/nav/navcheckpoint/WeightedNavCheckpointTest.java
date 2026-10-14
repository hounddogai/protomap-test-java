package com.acme.finance.investor.nav.navcheckpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedNavCheckpointTest {
    @Test
    void startsInOpen() {
        WeightedNavCheckpoint item = WeightedNavCheckpoints.newWeightedNavCheckpoint("code-157", "label-98");
        assertEquals(WeightedNavCheckpointStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        WeightedNavCheckpoint item = WeightedNavCheckpoints.newWeightedNavCheckpoint("code-157", "label-98");
        try {
            item.moveTo(WeightedNavCheckpointStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedNavCheckpointStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        WeightedNavCheckpoint item = WeightedNavCheckpoints.newWeightedNavCheckpoint("code-157", "label-98");
        item.setStatus(WeightedNavCheckpointStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedNavCheckpointStatus.OPEN), "move");
    }
}
