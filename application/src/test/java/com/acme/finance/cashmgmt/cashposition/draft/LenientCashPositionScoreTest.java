package com.acme.finance.cashmgmt.cashposition.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCashPositionScoreTest {
    @Test
    void startsInIdle() {
        LenientCashPositionScore item = LenientCashPositionScores.newLenientCashPositionScore("code-204", "title-465");
        assertEquals(LenientCashPositionScoreStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        LenientCashPositionScore item = LenientCashPositionScores.newLenientCashPositionScore("code-204", "title-465");
        try {
            item.moveTo(LenientCashPositionScoreStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientCashPositionScoreStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LenientCashPositionScore item = LenientCashPositionScores.newLenientCashPositionScore("code-204", "title-465");
        item.setStatus(LenientCashPositionScoreStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientCashPositionScoreStatus.IDLE), "move");
    }
}
