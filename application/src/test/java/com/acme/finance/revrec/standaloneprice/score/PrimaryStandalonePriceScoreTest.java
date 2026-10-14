package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryStandalonePriceScoreTest {
    @Test
    void startsInNew() {
        PrimaryStandalonePriceScore item = PrimaryStandalonePriceScores.newPrimaryStandalonePriceScore("code-574", "label-789");
        assertEquals(PrimaryStandalonePriceScoreStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        PrimaryStandalonePriceScore item = PrimaryStandalonePriceScores.newPrimaryStandalonePriceScore("code-574", "label-789");
        try {
            item.moveTo(PrimaryStandalonePriceScoreStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryStandalonePriceScoreStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PrimaryStandalonePriceScore item = PrimaryStandalonePriceScores.newPrimaryStandalonePriceScore("code-574", "label-789");
        item.setStatus(PrimaryStandalonePriceScoreStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryStandalonePriceScoreStatus.NEW), "move");
    }
}
