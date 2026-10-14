package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingStatutoryReturnScoreTest {
    @Test
    void startsInCreated() {
        PendingStatutoryReturnScore item = PendingStatutoryReturnScores.newPendingStatutoryReturnScore("code-181", "name-291");
        assertEquals(PendingStatutoryReturnScoreStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        PendingStatutoryReturnScore item = PendingStatutoryReturnScores.newPendingStatutoryReturnScore("code-181", "name-291");
        try {
            item.moveTo(PendingStatutoryReturnScoreStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingStatutoryReturnScoreStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PendingStatutoryReturnScore item = PendingStatutoryReturnScores.newPendingStatutoryReturnScore("code-181", "name-291");
        item.setStatus(PendingStatutoryReturnScoreStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingStatutoryReturnScoreStatus.CREATED), "move");
    }
}
