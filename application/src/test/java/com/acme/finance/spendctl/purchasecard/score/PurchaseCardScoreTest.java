package com.acme.finance.spendctl.purchasecard.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardScoreTest {
    @Test
    void startsInIdle() {
        PurchaseCardScore item = PurchaseCardScores.newPurchaseCardScore("code-713", "title-791");
        assertEquals(PurchaseCardScoreStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        PurchaseCardScore item = PurchaseCardScores.newPurchaseCardScore("code-713", "title-791");
        try {
            item.moveTo(PurchaseCardScoreStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardScoreStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PurchaseCardScore item = PurchaseCardScores.newPurchaseCardScore("code-713", "title-791");
        item.setStatus(PurchaseCardScoreStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardScoreStatus.IDLE), "move");
    }
}
