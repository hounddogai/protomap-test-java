package com.acme.finance.credit.collateral.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalCollateralScoreTest {
    @Test
    void startsInIdle() {
        SeasonalCollateralScore item = SeasonalCollateralScores.newSeasonalCollateralScore("code-288", "name-280");
        assertEquals(SeasonalCollateralScoreStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        SeasonalCollateralScore item = SeasonalCollateralScores.newSeasonalCollateralScore("code-288", "name-280");
        try {
            item.moveTo(SeasonalCollateralScoreStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalCollateralScoreStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SeasonalCollateralScore item = SeasonalCollateralScores.newSeasonalCollateralScore("code-288", "name-280");
        item.setStatus(SeasonalCollateralScoreStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalCollateralScoreStatus.IDLE), "move");
    }
}
