package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantScoreTest {
    @Test
    void startsInRequested() {
        CovenantScore item = CovenantScores.newCovenantScore("code-510", "name-746");
        assertEquals(CovenantScoreStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        CovenantScore item = CovenantScores.newCovenantScore("code-510", "name-746");
        try {
            item.moveTo(CovenantScoreStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantScoreStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CovenantScore item = CovenantScores.newCovenantScore("code-510", "name-746");
        item.setStatus(CovenantScoreStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantScoreStatus.REQUESTED), "move");
    }
}
