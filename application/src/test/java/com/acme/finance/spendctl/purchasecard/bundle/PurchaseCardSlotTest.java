package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardSlotTest {
    @Test
    void startsInDraft() {
        PurchaseCardSlot item = PurchaseCardSlots.newPurchaseCardSlot("code-579", "title-616");
        assertEquals(PurchaseCardSlotStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        PurchaseCardSlot item = PurchaseCardSlots.newPurchaseCardSlot("code-579", "title-616");
        try {
            item.moveTo(PurchaseCardSlotStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardSlotStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PurchaseCardSlot item = PurchaseCardSlots.newPurchaseCardSlot("code-579", "title-616");
        item.setStatus(PurchaseCardSlotStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardSlotStatus.DRAFT), "move");
    }
}
