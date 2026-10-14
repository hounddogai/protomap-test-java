package com.acme.finance.spendctl.purchasecard.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPurchaseCardSlotTest {
    @Test
    void startsInDraft() {
        LegacyPurchaseCardSlot item = LegacyPurchaseCardSlots.newLegacyPurchaseCardSlot("code-667", "label-328");
        assertEquals(LegacyPurchaseCardSlotStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        LegacyPurchaseCardSlot item = LegacyPurchaseCardSlots.newLegacyPurchaseCardSlot("code-667", "label-328");
        try {
            item.moveTo(LegacyPurchaseCardSlotStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyPurchaseCardSlotStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LegacyPurchaseCardSlot item = LegacyPurchaseCardSlots.newLegacyPurchaseCardSlot("code-667", "label-328");
        item.setStatus(LegacyPurchaseCardSlotStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyPurchaseCardSlotStatus.DRAFT), "move");
    }
}
