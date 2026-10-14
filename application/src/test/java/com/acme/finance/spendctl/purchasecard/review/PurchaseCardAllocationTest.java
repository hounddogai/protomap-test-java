package com.acme.finance.spendctl.purchasecard.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardAllocationTest {
    @Test
    void startsInProposed() {
        PurchaseCardAllocation item = PurchaseCardAllocations.newPurchaseCardAllocation("code-402", "label-74");
        assertEquals(PurchaseCardAllocationStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        PurchaseCardAllocation item = PurchaseCardAllocations.newPurchaseCardAllocation("code-402", "label-74");
        try {
            item.moveTo(PurchaseCardAllocationStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardAllocationStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PurchaseCardAllocation item = PurchaseCardAllocations.newPurchaseCardAllocation("code-402", "label-74");
        item.setStatus(PurchaseCardAllocationStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardAllocationStatus.PROPOSED), "move");
    }
}
