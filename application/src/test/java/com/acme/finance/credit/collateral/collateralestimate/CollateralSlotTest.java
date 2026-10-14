package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralSlotTest {
    @Test
    void startsInIdle() {
        CollateralSlot item = CollateralSlots.newCollateralSlot("code-216", "label-333");
        assertEquals(CollateralSlotStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        CollateralSlot item = CollateralSlots.newCollateralSlot("code-216", "label-333");
        try {
            item.moveTo(CollateralSlotStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralSlotStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CollateralSlot item = CollateralSlots.newCollateralSlot("code-216", "label-333");
        item.setStatus(CollateralSlotStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralSlotStatus.IDLE), "move");
    }
}
