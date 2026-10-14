package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalScoreTest {
    @Test
    void startsInRequested() {
        JournalScore item = JournalScores.newJournalScore("code-671", "title-449");
        assertEquals(JournalScoreStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        JournalScore item = JournalScores.newJournalScore("code-671", "title-449");
        try {
            item.moveTo(JournalScoreStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(JournalScoreStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        JournalScore item = JournalScores.newJournalScore("code-671", "title-449");
        item.setStatus(JournalScoreStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(JournalScoreStatus.REQUESTED), "move");
    }
}
