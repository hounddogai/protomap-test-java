package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictFilingCheckpointTest {
    @Test
    void startsInProposed() {
        StrictFilingCheckpoint item = StrictFilingCheckpoints.newStrictFilingCheckpoint("code-369", "name-282");
        assertEquals(StrictFilingCheckpointStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        StrictFilingCheckpoint item = StrictFilingCheckpoints.newStrictFilingCheckpoint("code-369", "name-282");
        try {
            item.moveTo(StrictFilingCheckpointStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictFilingCheckpointStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        StrictFilingCheckpoint item = StrictFilingCheckpoints.newStrictFilingCheckpoint("code-369", "name-282");
        item.setStatus(StrictFilingCheckpointStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictFilingCheckpointStatus.PROPOSED), "move");
    }
}
