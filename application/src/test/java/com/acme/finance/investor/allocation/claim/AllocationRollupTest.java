package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationRollupTest {
    @Test
    void startsInPlanned() {
        AllocationRollup item = AllocationRollups.newAllocationRollup("code-975", "name-92");
        assertEquals(AllocationRollupStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        AllocationRollup item = AllocationRollups.newAllocationRollup("code-975", "name-92");
        try {
            item.moveTo(AllocationRollupStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationRollupStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AllocationRollup item = AllocationRollups.newAllocationRollup("code-975", "name-92");
        item.setStatus(AllocationRollupStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationRollupStatus.PLANNED), "move");
    }
}
