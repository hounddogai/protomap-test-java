package com.acme.finance.regreport.statutoryreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnScoreTest {
    @Test
    void startsInNew() {
        LegacyStatutoryReturnScore item = LegacyStatutoryReturnScores.newLegacyStatutoryReturnScore("code-412", "label-418");
        assertEquals(LegacyStatutoryReturnScoreStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        LegacyStatutoryReturnScore item = LegacyStatutoryReturnScores.newLegacyStatutoryReturnScore("code-412", "label-418");
        try {
            item.moveTo(LegacyStatutoryReturnScoreStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyStatutoryReturnScoreStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LegacyStatutoryReturnScore item = LegacyStatutoryReturnScores.newLegacyStatutoryReturnScore("code-412", "label-418");
        item.setStatus(LegacyStatutoryReturnScoreStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyStatutoryReturnScoreStatus.NEW), "move");
    }
}
