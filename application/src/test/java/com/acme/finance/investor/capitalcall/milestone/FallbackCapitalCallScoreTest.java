package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCapitalCallScoreTest {
    @Test
    void startsInPlanned() {
        FallbackCapitalCallScore item = FallbackCapitalCallScores.newFallbackCapitalCallScore("code-834", "label-94");
        assertEquals(FallbackCapitalCallScoreStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        FallbackCapitalCallScore item = FallbackCapitalCallScores.newFallbackCapitalCallScore("code-834", "label-94");
        try {
            item.moveTo(FallbackCapitalCallScoreStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackCapitalCallScoreStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FallbackCapitalCallScore item = FallbackCapitalCallScores.newFallbackCapitalCallScore("code-834", "label-94");
        item.setStatus(FallbackCapitalCallScoreStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackCapitalCallScoreStatus.PLANNED), "move");
    }
}
