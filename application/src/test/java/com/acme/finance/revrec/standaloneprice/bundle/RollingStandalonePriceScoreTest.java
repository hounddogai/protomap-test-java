package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingStandalonePriceScoreTest {
    @Test
    void startsInNew() {
        RollingStandalonePriceScore item = RollingStandalonePriceScores.newRollingStandalonePriceScore("code-93", "name-609");
        assertEquals(RollingStandalonePriceScoreStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        RollingStandalonePriceScore item = RollingStandalonePriceScores.newRollingStandalonePriceScore("code-93", "name-609");
        try {
            item.moveTo(RollingStandalonePriceScoreStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingStandalonePriceScoreStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RollingStandalonePriceScore item = RollingStandalonePriceScores.newRollingStandalonePriceScore("code-93", "name-609");
        item.setStatus(RollingStandalonePriceScoreStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingStandalonePriceScoreStatus.NEW), "move");
    }
}
