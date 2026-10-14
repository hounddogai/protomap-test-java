package com.acme.finance.credit.covenant.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyCovenantScoreTest {
    @Test
    void startsInNew() {
        LegacyCovenantScore item = LegacyCovenantScores.newLegacyCovenantScore("code-793", "name-997");
        assertEquals(LegacyCovenantScoreStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        LegacyCovenantScore item = LegacyCovenantScores.newLegacyCovenantScore("code-793", "name-997");
        try {
            item.moveTo(LegacyCovenantScoreStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyCovenantScoreStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LegacyCovenantScore item = LegacyCovenantScores.newLegacyCovenantScore("code-793", "name-997");
        item.setStatus(LegacyCovenantScoreStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyCovenantScoreStatus.NEW), "move");
    }
}
