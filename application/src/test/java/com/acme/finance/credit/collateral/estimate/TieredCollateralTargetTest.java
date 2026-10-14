package com.acme.finance.credit.collateral.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredCollateralTargetTest {
    @Test
    void startsInNew() {
        TieredCollateralTarget item = TieredCollateralTargets.newTieredCollateralTarget("code-703", "label-612");
        assertEquals(TieredCollateralTargetStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        TieredCollateralTarget item = TieredCollateralTargets.newTieredCollateralTarget("code-703", "label-612");
        try {
            item.moveTo(TieredCollateralTargetStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredCollateralTargetStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TieredCollateralTarget item = TieredCollateralTargets.newTieredCollateralTarget("code-703", "label-612");
        item.setStatus(TieredCollateralTargetStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredCollateralTargetStatus.NEW), "move");
    }
}
