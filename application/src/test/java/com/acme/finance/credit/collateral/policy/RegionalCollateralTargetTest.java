package com.acme.finance.credit.collateral.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalCollateralTargetTest {
    @Test
    void startsInNew() {
        RegionalCollateralTarget item = RegionalCollateralTargets.newRegionalCollateralTarget("code-2", "name-753");
        assertEquals(RegionalCollateralTargetStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        RegionalCollateralTarget item = RegionalCollateralTargets.newRegionalCollateralTarget("code-2", "name-753");
        try {
            item.moveTo(RegionalCollateralTargetStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalCollateralTargetStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RegionalCollateralTarget item = RegionalCollateralTargets.newRegionalCollateralTarget("code-2", "name-753");
        item.setStatus(RegionalCollateralTargetStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalCollateralTargetStatus.NEW), "move");
    }
}
