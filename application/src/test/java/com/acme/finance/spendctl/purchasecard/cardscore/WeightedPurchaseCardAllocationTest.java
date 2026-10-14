package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPurchaseCardAllocationTest {
    @Test
    void startsInRequested() {
        WeightedPurchaseCardAllocation item = WeightedPurchaseCardAllocations.newWeightedPurchaseCardAllocation("code-166", "label-620");
        assertEquals(WeightedPurchaseCardAllocationStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        WeightedPurchaseCardAllocation item = WeightedPurchaseCardAllocations.newWeightedPurchaseCardAllocation("code-166", "label-620");
        try {
            item.moveTo(WeightedPurchaseCardAllocationStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedPurchaseCardAllocationStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        WeightedPurchaseCardAllocation item = WeightedPurchaseCardAllocations.newWeightedPurchaseCardAllocation("code-166", "label-620");
        item.setStatus(WeightedPurchaseCardAllocationStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedPurchaseCardAllocationStatus.REQUESTED), "move");
    }
}
