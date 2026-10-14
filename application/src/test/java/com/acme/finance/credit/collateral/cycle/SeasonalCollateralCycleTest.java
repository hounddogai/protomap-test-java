package com.acme.finance.credit.collateral.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalCollateralCycleTest {
    @Test
    void startsInProposed() {
        SeasonalCollateralCycle item = SeasonalCollateralCycles.newSeasonalCollateralCycle("code-98", "label-392");
        assertEquals(SeasonalCollateralCycleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        SeasonalCollateralCycle item = SeasonalCollateralCycles.newSeasonalCollateralCycle("code-98", "label-392");
        try {
            item.moveTo(SeasonalCollateralCycleStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalCollateralCycleStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        SeasonalCollateralCycle item = SeasonalCollateralCycles.newSeasonalCollateralCycle("code-98", "label-392");
        item.setStatus(SeasonalCollateralCycleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalCollateralCycleStatus.PROPOSED), "move");
    }
}
