package com.acme.finance.spendctl.purchasecard.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardAdjustmentTest {
    @Test
    void startsInIdle() {
        PurchaseCardAdjustment item = PurchaseCardAdjustments.newPurchaseCardAdjustment("code-476", "name-97");
        assertEquals(PurchaseCardAdjustmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        PurchaseCardAdjustment item = PurchaseCardAdjustments.newPurchaseCardAdjustment("code-476", "name-97");
        try {
            item.moveTo(PurchaseCardAdjustmentStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardAdjustmentStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PurchaseCardAdjustment item = PurchaseCardAdjustments.newPurchaseCardAdjustment("code-476", "name-97");
        item.setStatus(PurchaseCardAdjustmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardAdjustmentStatus.IDLE), "move");
    }
}
