package com.acme.finance.investor.allocation.allocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationGroupTest {
    @Test
    void startsInCreated() {
        AllocationGroup item = AllocationGroups.newAllocationGroup("code-455", "label-550");
        assertEquals(AllocationGroupStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        AllocationGroup item = AllocationGroups.newAllocationGroup("code-455", "label-550");
        try {
            item.moveTo(AllocationGroupStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationGroupStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AllocationGroup item = AllocationGroups.newAllocationGroup("code-455", "label-550");
        item.setStatus(AllocationGroupStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationGroupStatus.CREATED), "move");
    }
}
