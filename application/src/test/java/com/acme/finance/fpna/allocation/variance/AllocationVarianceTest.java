package com.acme.finance.fpna.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationVarianceTest {
    @Test
    void startsInRequested() {
        AllocationVariance item = AllocationVariances.newAllocationVariance("code-454", "name-307");
        assertEquals(AllocationVarianceStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        AllocationVariance item = AllocationVariances.newAllocationVariance("code-454", "name-307");
        try {
            item.moveTo(AllocationVarianceStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationVarianceStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AllocationVariance item = AllocationVariances.newAllocationVariance("code-454", "name-307");
        item.setStatus(AllocationVarianceStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationVarianceStatus.REQUESTED), "move");
    }
}
