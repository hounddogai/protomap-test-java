package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationBundleTest {
    @Test
    void startsInPlanned() {
        AllocationBundle item = AllocationBundles.newAllocationBundle("code-392", "label-527");
        assertEquals(AllocationBundleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        AllocationBundle item = AllocationBundles.newAllocationBundle("code-392", "label-527");
        try {
            item.moveTo(AllocationBundleStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationBundleStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AllocationBundle item = AllocationBundles.newAllocationBundle("code-392", "label-527");
        item.setStatus(AllocationBundleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationBundleStatus.PLANNED), "move");
    }
}
