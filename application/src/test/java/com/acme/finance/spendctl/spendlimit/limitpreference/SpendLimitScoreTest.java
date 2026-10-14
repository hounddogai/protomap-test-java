package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitScoreTest {
    @Test
    void startsInIdle() {
        SpendLimitScore item = SpendLimitScores.newSpendLimitScore("code-114", "name-557");
        assertEquals(SpendLimitScoreStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        SpendLimitScore item = SpendLimitScores.newSpendLimitScore("code-114", "name-557");
        try {
            item.moveTo(SpendLimitScoreStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitScoreStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SpendLimitScore item = SpendLimitScores.newSpendLimitScore("code-114", "name-557");
        item.setStatus(SpendLimitScoreStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitScoreStatus.IDLE), "move");
    }
}
