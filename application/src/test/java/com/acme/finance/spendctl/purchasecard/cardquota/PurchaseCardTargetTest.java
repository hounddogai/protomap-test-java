package com.acme.finance.spendctl.purchasecard.cardquota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardTargetTest {
    @Test
    void startsInDraft() {
        PurchaseCardTarget item = PurchaseCardTargets.newPurchaseCardTarget("code-350", "title-598");
        assertEquals(PurchaseCardTargetStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        PurchaseCardTarget item = PurchaseCardTargets.newPurchaseCardTarget("code-350", "title-598");
        try {
            item.moveTo(PurchaseCardTargetStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardTargetStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PurchaseCardTarget item = PurchaseCardTargets.newPurchaseCardTarget("code-350", "title-598");
        item.setStatus(PurchaseCardTargetStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardTargetStatus.DRAFT), "move");
    }
}
