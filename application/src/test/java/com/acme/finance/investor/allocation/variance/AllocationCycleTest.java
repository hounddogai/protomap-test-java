package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationCycleTest {
    @Test
    void startsInCreated() {
        AllocationCycle item = AllocationCycles.newAllocationCycle("code-937", "title-156");
        assertEquals(AllocationCycleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        AllocationCycle item = AllocationCycles.newAllocationCycle("code-937", "title-156");
        try {
            item.moveTo(AllocationCycleStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationCycleStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AllocationCycle item = AllocationCycles.newAllocationCycle("code-937", "title-156");
        item.setStatus(AllocationCycleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationCycleStatus.CREATED), "move");
    }
}
