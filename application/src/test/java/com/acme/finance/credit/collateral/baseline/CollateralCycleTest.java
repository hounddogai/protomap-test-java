package com.acme.finance.credit.collateral.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralCycleTest {
    @Test
    void startsInCreated() {
        CollateralCycle item = CollateralCycles.newCollateralCycle("code-527", "name-672");
        assertEquals(CollateralCycleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        CollateralCycle item = CollateralCycles.newCollateralCycle("code-527", "name-672");
        try {
            item.moveTo(CollateralCycleStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralCycleStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CollateralCycle item = CollateralCycles.newCollateralCycle("code-527", "name-672");
        item.setStatus(CollateralCycleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralCycleStatus.CREATED), "move");
    }
}
