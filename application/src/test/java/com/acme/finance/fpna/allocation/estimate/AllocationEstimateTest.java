package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationEstimateTest {
    @Test
    void startsInDraft() {
        AllocationEstimate item = AllocationEstimates.newAllocationEstimate("code-849", "name-7");
        assertEquals(AllocationEstimateStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        AllocationEstimate item = AllocationEstimates.newAllocationEstimate("code-849", "name-7");
        try {
            item.moveTo(AllocationEstimateStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationEstimateStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AllocationEstimate item = AllocationEstimates.newAllocationEstimate("code-849", "name-7");
        item.setStatus(AllocationEstimateStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationEstimateStatus.DRAFT), "move");
    }
}
