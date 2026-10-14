package com.acme.finance.spendctl.purchasecard.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardPlanTest {
    @Test
    void startsInIdle() {
        PurchaseCardPlan item = PurchaseCardPlans.newPurchaseCardPlan("code-89", "title-326");
        assertEquals(PurchaseCardPlanStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        PurchaseCardPlan item = PurchaseCardPlans.newPurchaseCardPlan("code-89", "title-326");
        try {
            item.moveTo(PurchaseCardPlanStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardPlanStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PurchaseCardPlan item = PurchaseCardPlans.newPurchaseCardPlan("code-89", "title-326");
        item.setStatus(PurchaseCardPlanStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardPlanStatus.IDLE), "move");
    }
}
