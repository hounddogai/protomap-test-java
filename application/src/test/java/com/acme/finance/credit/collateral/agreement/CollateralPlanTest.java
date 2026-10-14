package com.acme.finance.credit.collateral.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralPlanTest {
    @Test
    void startsInIdle() {
        CollateralPlan item = CollateralPlans.newCollateralPlan("code-658", "title-384");
        assertEquals(CollateralPlanStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        CollateralPlan item = CollateralPlans.newCollateralPlan("code-658", "title-384");
        try {
            item.moveTo(CollateralPlanStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralPlanStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CollateralPlan item = CollateralPlans.newCollateralPlan("code-658", "title-384");
        item.setStatus(CollateralPlanStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralPlanStatus.IDLE), "move");
    }
}
