package com.acme.finance.spendctl.purchasecard.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPurchaseCardSlotTest {
    @Test
    void startsInPlanned() {
        ManualPurchaseCardSlot item = ManualPurchaseCardSlots.newManualPurchaseCardSlot("code-36", "label-773");
        assertEquals(ManualPurchaseCardSlotStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        ManualPurchaseCardSlot item = ManualPurchaseCardSlots.newManualPurchaseCardSlot("code-36", "label-773");
        try {
            item.moveTo(ManualPurchaseCardSlotStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualPurchaseCardSlotStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ManualPurchaseCardSlot item = ManualPurchaseCardSlots.newManualPurchaseCardSlot("code-36", "label-773");
        item.setStatus(ManualPurchaseCardSlotStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualPurchaseCardSlotStatus.PLANNED), "move");
    }
}
