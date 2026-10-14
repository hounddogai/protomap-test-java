package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationOverrideTest {
    @Test
    void startsInOpen() {
        AllocationOverride item = AllocationOverrides.newAllocationOverride("code-425", "label-391");
        assertEquals(AllocationOverrideStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        AllocationOverride item = AllocationOverrides.newAllocationOverride("code-425", "label-391");
        try {
            item.moveTo(AllocationOverrideStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationOverrideStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AllocationOverride item = AllocationOverrides.newAllocationOverride("code-425", "label-391");
        item.setStatus(AllocationOverrideStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationOverrideStatus.OPEN), "move");
    }
}
