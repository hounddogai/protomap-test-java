package com.acme.finance.credit.collateral.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralScoreTest {
    @Test
    void startsInCreated() {
        CollateralScore item = CollateralScores.newCollateralScore("code-508", "name-792");
        assertEquals(CollateralScoreStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        CollateralScore item = CollateralScores.newCollateralScore("code-508", "name-792");
        try {
            item.moveTo(CollateralScoreStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralScoreStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CollateralScore item = CollateralScores.newCollateralScore("code-508", "name-792");
        item.setStatus(CollateralScoreStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralScoreStatus.CREATED), "move");
    }
}
