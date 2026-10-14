package com.acme.finance.spendctl.purchasecard.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardLedgerTest {
    @Test
    void startsInPlanned() {
        PurchaseCardLedger item = PurchaseCardLedgers.newPurchaseCardLedger("code-600", "name-234");
        assertEquals(PurchaseCardLedgerStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        PurchaseCardLedger item = PurchaseCardLedgers.newPurchaseCardLedger("code-600", "name-234");
        try {
            item.moveTo(PurchaseCardLedgerStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardLedgerStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PurchaseCardLedger item = PurchaseCardLedgers.newPurchaseCardLedger("code-600", "name-234");
        item.setStatus(PurchaseCardLedgerStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardLedgerStatus.PLANNED), "move");
    }
}
