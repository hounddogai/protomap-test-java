package com.acme.finance.closeops.periodclose.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptivePeriodCloseScoreTest {
    @Test
    void startsInIdle() {
        AdaptivePeriodCloseScore item = AdaptivePeriodCloseScores.newAdaptivePeriodCloseScore("code-592", "name-535");
        assertEquals(AdaptivePeriodCloseScoreStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        AdaptivePeriodCloseScore item = AdaptivePeriodCloseScores.newAdaptivePeriodCloseScore("code-592", "name-535");
        try {
            item.moveTo(AdaptivePeriodCloseScoreStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptivePeriodCloseScoreStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AdaptivePeriodCloseScore item = AdaptivePeriodCloseScores.newAdaptivePeriodCloseScore("code-592", "name-535");
        item.setStatus(AdaptivePeriodCloseScoreStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptivePeriodCloseScoreStatus.IDLE), "move");
    }
}
