package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceScoreTest {
    @Test
    void startsInPlanned() {
        StandalonePriceScore item = StandalonePriceScores.newStandalonePriceScore("code-238", "title-688");
        assertEquals(StandalonePriceScoreStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        StandalonePriceScore item = StandalonePriceScores.newStandalonePriceScore("code-238", "title-688");
        try {
            item.moveTo(StandalonePriceScoreStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceScoreStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        StandalonePriceScore item = StandalonePriceScores.newStandalonePriceScore("code-238", "title-688");
        item.setStatus(StandalonePriceScoreStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceScoreStatus.PLANNED), "move");
    }
}
