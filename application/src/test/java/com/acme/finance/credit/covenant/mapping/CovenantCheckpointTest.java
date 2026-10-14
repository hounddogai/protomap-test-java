package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantCheckpointTest {
    @Test
    void startsInOpen() {
        CovenantCheckpoint item = CovenantCheckpoints.newCovenantCheckpoint("code-979", "name-718");
        assertEquals(CovenantCheckpointStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        CovenantCheckpoint item = CovenantCheckpoints.newCovenantCheckpoint("code-979", "name-718");
        try {
            item.moveTo(CovenantCheckpointStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantCheckpointStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CovenantCheckpoint item = CovenantCheckpoints.newCovenantCheckpoint("code-979", "name-718");
        item.setStatus(CovenantCheckpointStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantCheckpointStatus.OPEN), "move");
    }
}
