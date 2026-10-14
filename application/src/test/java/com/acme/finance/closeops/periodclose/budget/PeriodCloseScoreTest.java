package com.acme.finance.closeops.periodclose.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseScoreTest {
    @Test
    void startsInDraft() {
        PeriodCloseScore item = PeriodCloseScores.newPeriodCloseScore("code-53", "name-339");
        assertEquals(PeriodCloseScoreStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        PeriodCloseScore item = PeriodCloseScores.newPeriodCloseScore("code-53", "name-339");
        try {
            item.moveTo(PeriodCloseScoreStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseScoreStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PeriodCloseScore item = PeriodCloseScores.newPeriodCloseScore("code-53", "name-339");
        item.setStatus(PeriodCloseScoreStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseScoreStatus.DRAFT), "move");
    }
}
