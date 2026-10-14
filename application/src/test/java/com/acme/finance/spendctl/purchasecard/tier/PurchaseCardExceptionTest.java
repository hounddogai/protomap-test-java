package com.acme.finance.spendctl.purchasecard.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardExceptionTest {
    @Test
    void startsInIdle() {
        PurchaseCardException item = PurchaseCardExceptions.newPurchaseCardException("code-352", "name-645");
        assertEquals(PurchaseCardExceptionStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        PurchaseCardException item = PurchaseCardExceptions.newPurchaseCardException("code-352", "name-645");
        try {
            item.moveTo(PurchaseCardExceptionStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardExceptionStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PurchaseCardException item = PurchaseCardExceptions.newPurchaseCardException("code-352", "name-645");
        item.setStatus(PurchaseCardExceptionStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardExceptionStatus.IDLE), "move");
    }
}
