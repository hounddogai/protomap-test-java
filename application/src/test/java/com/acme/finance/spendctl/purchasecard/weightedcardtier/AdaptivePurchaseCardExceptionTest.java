package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptivePurchaseCardExceptionTest {
    @Test
    void startsInIdle() {
        AdaptivePurchaseCardException item = AdaptivePurchaseCardExceptions.newAdaptivePurchaseCardException("code-682", "name-94");
        assertEquals(AdaptivePurchaseCardExceptionStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        AdaptivePurchaseCardException item = AdaptivePurchaseCardExceptions.newAdaptivePurchaseCardException("code-682", "name-94");
        try {
            item.moveTo(AdaptivePurchaseCardExceptionStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptivePurchaseCardExceptionStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AdaptivePurchaseCardException item = AdaptivePurchaseCardExceptions.newAdaptivePurchaseCardException("code-682", "name-94");
        item.setStatus(AdaptivePurchaseCardExceptionStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptivePurchaseCardExceptionStatus.IDLE), "move");
    }
}
