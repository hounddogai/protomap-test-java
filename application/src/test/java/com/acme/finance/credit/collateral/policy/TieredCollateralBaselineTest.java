package com.acme.finance.credit.collateral.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredCollateralBaselineTest {
    @Test
    void startsInRequested() {
        TieredCollateralBaseline item = TieredCollateralBaselines.newTieredCollateralBaseline("code-428", "label-724");
        assertEquals(TieredCollateralBaselineStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        TieredCollateralBaseline item = TieredCollateralBaselines.newTieredCollateralBaseline("code-428", "label-724");
        try {
            item.moveTo(TieredCollateralBaselineStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredCollateralBaselineStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TieredCollateralBaseline item = TieredCollateralBaselines.newTieredCollateralBaseline("code-428", "label-724");
        item.setStatus(TieredCollateralBaselineStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredCollateralBaselineStatus.REQUESTED), "move");
    }
}
