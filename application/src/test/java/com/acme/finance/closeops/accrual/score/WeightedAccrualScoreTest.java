package com.acme.finance.closeops.accrual.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedAccrualScoreTest {
    @Test
    void startsInIdle() {
        WeightedAccrualScore item = WeightedAccrualScores.newWeightedAccrualScore("code-659", "title-957");
        assertEquals(WeightedAccrualScoreStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        WeightedAccrualScore item = WeightedAccrualScores.newWeightedAccrualScore("code-659", "title-957");
        try {
            item.moveTo(WeightedAccrualScoreStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedAccrualScoreStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        WeightedAccrualScore item = WeightedAccrualScores.newWeightedAccrualScore("code-659", "title-957");
        item.setStatus(WeightedAccrualScoreStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedAccrualScoreStatus.IDLE), "move");
    }
}
