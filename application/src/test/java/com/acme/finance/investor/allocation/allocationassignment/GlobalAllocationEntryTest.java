package com.acme.finance.investor.allocation.allocationassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalAllocationEntryTest {
    @Test
    void startsInCreated() {
        GlobalAllocationEntry item = GlobalAllocationEntries.newGlobalAllocationEntry("code-947", "name-612");
        assertEquals(GlobalAllocationEntryStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        GlobalAllocationEntry item = GlobalAllocationEntries.newGlobalAllocationEntry("code-947", "name-612");
        try {
            item.moveTo(GlobalAllocationEntryStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalAllocationEntryStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        GlobalAllocationEntry item = GlobalAllocationEntries.newGlobalAllocationEntry("code-947", "name-612");
        item.setStatus(GlobalAllocationEntryStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalAllocationEntryStatus.CREATED), "move");
    }
}
