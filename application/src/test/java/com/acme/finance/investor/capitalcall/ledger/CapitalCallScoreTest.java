package com.acme.finance.investor.capitalcall.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallScoreTest {
    @Test
    void startsInRequested() {
        CapitalCallScore item = CapitalCallScores.newCapitalCallScore("code-948", "title-368");
        assertEquals(CapitalCallScoreStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        CapitalCallScore item = CapitalCallScores.newCapitalCallScore("code-948", "title-368");
        try {
            item.moveTo(CapitalCallScoreStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallScoreStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CapitalCallScore item = CapitalCallScores.newCapitalCallScore("code-948", "title-368");
        item.setStatus(CapitalCallScoreStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallScoreStatus.REQUESTED), "move");
    }
}
