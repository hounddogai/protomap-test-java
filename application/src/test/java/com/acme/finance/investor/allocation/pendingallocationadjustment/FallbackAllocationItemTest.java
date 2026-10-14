package com.acme.finance.investor.allocation.pendingallocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackAllocationItemTest {
    @Test
    void startsInOpen() {
        FallbackAllocationItem item = FallbackAllocationItems.newFallbackAllocationItem("code-931", "name-569");
        assertEquals(FallbackAllocationItemStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        FallbackAllocationItem item = FallbackAllocationItems.newFallbackAllocationItem("code-931", "name-569");
        try {
            item.moveTo(FallbackAllocationItemStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackAllocationItemStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        FallbackAllocationItem item = FallbackAllocationItems.newFallbackAllocationItem("code-931", "name-569");
        item.setStatus(FallbackAllocationItemStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackAllocationItemStatus.OPEN), "move");
    }
}
