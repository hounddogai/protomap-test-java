package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardRequestTest {
    @Test
    void startsInPlanned() {
        PurchaseCardRequest item = PurchaseCardRequests.newPurchaseCardRequest("code-72", "title-46");
        assertEquals(PurchaseCardRequestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        PurchaseCardRequest item = PurchaseCardRequests.newPurchaseCardRequest("code-72", "title-46");
        try {
            item.moveTo(PurchaseCardRequestStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardRequestStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PurchaseCardRequest item = PurchaseCardRequests.newPurchaseCardRequest("code-72", "title-46");
        item.setStatus(PurchaseCardRequestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardRequestStatus.PLANNED), "move");
    }
}
