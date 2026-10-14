package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingScoreTest {
    @Test
    void startsInRequested() {
        FilingScore item = FilingScores.newFilingScore("code-264", "title-292");
        assertEquals(FilingScoreStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        FilingScore item = FilingScores.newFilingScore("code-264", "title-292");
        try {
            item.moveTo(FilingScoreStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingScoreStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FilingScore item = FilingScores.newFilingScore("code-264", "title-292");
        item.setStatus(FilingScoreStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingScoreStatus.REQUESTED), "move");
    }
}
