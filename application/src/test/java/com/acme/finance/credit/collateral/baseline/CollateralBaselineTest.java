package com.acme.finance.credit.collateral.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralBaselineTest {
    @Test
    void startsInIdle() {
        CollateralBaseline item = CollateralBaselines.newCollateralBaseline("code-926", "label-633");
        assertEquals(CollateralBaselineStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        CollateralBaseline item = CollateralBaselines.newCollateralBaseline("code-926", "label-633");
        try {
            item.moveTo(CollateralBaselineStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralBaselineStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CollateralBaseline item = CollateralBaselines.newCollateralBaseline("code-926", "label-633");
        item.setStatus(CollateralBaselineStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralBaselineStatus.IDLE), "move");
    }
}
