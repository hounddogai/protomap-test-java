package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalAllocationItemTest {
    @Test
    void startsInPlanned() {
        RegionalAllocationItem item = RegionalAllocationItems.newRegionalAllocationItem("code-80", "name-537");
        assertEquals(RegionalAllocationItemStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        RegionalAllocationItem item = RegionalAllocationItems.newRegionalAllocationItem("code-80", "name-537");
        try {
            item.moveTo(RegionalAllocationItemStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalAllocationItemStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RegionalAllocationItem item = RegionalAllocationItems.newRegionalAllocationItem("code-80", "name-537");
        item.setStatus(RegionalAllocationItemStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalAllocationItemStatus.PLANNED), "move");
    }
}
