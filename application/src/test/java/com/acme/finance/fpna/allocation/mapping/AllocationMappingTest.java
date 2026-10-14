package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationMappingTest {
    @Test
    void startsInIdle() {
        AllocationMapping item = AllocationMappings.newAllocationMapping("code-628", "label-124");
        assertEquals(AllocationMappingStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        AllocationMapping item = AllocationMappings.newAllocationMapping("code-628", "label-124");
        try {
            item.moveTo(AllocationMappingStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationMappingStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AllocationMapping item = AllocationMappings.newAllocationMapping("code-628", "label-124");
        item.setStatus(AllocationMappingStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationMappingStatus.IDLE), "move");
    }
}
