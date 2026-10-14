package com.acme.finance.spendctl.purchasecard.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardEntryTest {
    @Test
    void startsInPlanned() {
        PurchaseCardEntry item = PurchaseCardEntries.newPurchaseCardEntry("code-572", "title-810");
        assertEquals(PurchaseCardEntryStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        PurchaseCardEntry item = PurchaseCardEntries.newPurchaseCardEntry("code-572", "title-810");
        try {
            item.moveTo(PurchaseCardEntryStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardEntryStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PurchaseCardEntry item = PurchaseCardEntries.newPurchaseCardEntry("code-572", "title-810");
        item.setStatus(PurchaseCardEntryStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardEntryStatus.PLANNED), "move");
    }
}
