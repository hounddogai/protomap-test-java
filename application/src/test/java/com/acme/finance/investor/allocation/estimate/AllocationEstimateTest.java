package com.acme.finance.investor.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationEstimateTest {
    @Test
    void startsInRequested() {
        AllocationEstimate item = AllocationEstimates.newAllocationEstimate("code-578", "name-545");
        assertEquals(AllocationEstimateStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        AllocationEstimate item = AllocationEstimates.newAllocationEstimate("code-578", "name-545");
        try {
            item.moveTo(AllocationEstimateStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationEstimateStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AllocationEstimate item = AllocationEstimates.newAllocationEstimate("code-578", "name-545");
        item.setStatus(AllocationEstimateStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationEstimateStatus.REQUESTED), "move");
    }
}
