package com.acme.finance.investor.allocation.allocationitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedAllocationItemTest {
    @Test
    void startsInDraft() {
        WeightedAllocationItem item = WeightedAllocationItems.newWeightedAllocationItem("code-941", "label-837");
        assertEquals(WeightedAllocationItemStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        WeightedAllocationItem item = WeightedAllocationItems.newWeightedAllocationItem("code-941", "label-837");
        try {
            item.moveTo(WeightedAllocationItemStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedAllocationItemStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WeightedAllocationItem item = WeightedAllocationItems.newWeightedAllocationItem("code-941", "label-837");
        item.setStatus(WeightedAllocationItemStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedAllocationItemStatus.DRAFT), "move");
    }
}
