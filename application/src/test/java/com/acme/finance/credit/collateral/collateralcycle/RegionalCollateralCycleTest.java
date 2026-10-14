package com.acme.finance.credit.collateral.collateralcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalCollateralCycleTest {
    @Test
    void startsInRequested() {
        RegionalCollateralCycle item = RegionalCollateralCycles.newRegionalCollateralCycle("code-560", "label-661");
        assertEquals(RegionalCollateralCycleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        RegionalCollateralCycle item = RegionalCollateralCycles.newRegionalCollateralCycle("code-560", "label-661");
        try {
            item.moveTo(RegionalCollateralCycleStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalCollateralCycleStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RegionalCollateralCycle item = RegionalCollateralCycles.newRegionalCollateralCycle("code-560", "label-661");
        item.setStatus(RegionalCollateralCycleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalCollateralCycleStatus.REQUESTED), "move");
    }
}
