package com.acme.finance.cashmgmt.pool.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPoolScoreTest {
    @Test
    void startsInProposed() {
        ManualPoolScore item = ManualPoolScores.newManualPoolScore("code-289", "title-89");
        assertEquals(ManualPoolScoreStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ManualPoolScore item = ManualPoolScores.newManualPoolScore("code-289", "title-89");
        try {
            item.moveTo(ManualPoolScoreStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualPoolScoreStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ManualPoolScore item = ManualPoolScores.newManualPoolScore("code-289", "title-89");
        item.setStatus(ManualPoolScoreStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualPoolScoreStatus.PROPOSED), "move");
    }
}
