package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationOverrideTest {
    @Test
    void startsInDraft() {
        AllocationOverride item = AllocationOverrides.newAllocationOverride("code-787", "name-905");
        assertEquals(AllocationOverrideStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        AllocationOverride item = AllocationOverrides.newAllocationOverride("code-787", "name-905");
        try {
            item.moveTo(AllocationOverrideStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationOverrideStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AllocationOverride item = AllocationOverrides.newAllocationOverride("code-787", "name-905");
        item.setStatus(AllocationOverrideStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationOverrideStatus.DRAFT), "move");
    }
}
