package com.acme.finance.cashmgmt.forecast.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastScoreTest {
    @Test
    void startsInDraft() {
        ForecastScore item = ForecastScores.newForecastScore("code-484", "name-423");
        assertEquals(ForecastScoreStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        ForecastScore item = ForecastScores.newForecastScore("code-484", "name-423");
        try {
            item.moveTo(ForecastScoreStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastScoreStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ForecastScore item = ForecastScores.newForecastScore("code-484", "name-423");
        item.setStatus(ForecastScoreStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastScoreStatus.DRAFT), "move");
    }
}
