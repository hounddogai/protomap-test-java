package com.acme.finance.closeops.elimination.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationScoreTest {
    @Test
    void startsInCreated() {
        EliminationScore item = EliminationScores.newEliminationScore("code-832", "title-518");
        assertEquals(EliminationScoreStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        EliminationScore item = EliminationScores.newEliminationScore("code-832", "title-518");
        try {
            item.moveTo(EliminationScoreStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationScoreStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        EliminationScore item = EliminationScores.newEliminationScore("code-832", "title-518");
        item.setStatus(EliminationScoreStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationScoreStatus.CREATED), "move");
    }
}
