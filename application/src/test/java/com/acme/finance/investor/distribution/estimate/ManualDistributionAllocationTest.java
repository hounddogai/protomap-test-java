package com.acme.finance.investor.distribution.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualDistributionAllocationTest {
    @Test
    void startsInIdle() {
        ManualDistributionAllocation item = ManualDistributionAllocations.newManualDistributionAllocation("code-292", "name-75");
        assertEquals(ManualDistributionAllocationStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ManualDistributionAllocation item = ManualDistributionAllocations.newManualDistributionAllocation("code-292", "name-75");
        try {
            item.moveTo(ManualDistributionAllocationStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualDistributionAllocationStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ManualDistributionAllocation item = ManualDistributionAllocations.newManualDistributionAllocation("code-292", "name-75");
        item.setStatus(ManualDistributionAllocationStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualDistributionAllocationStatus.IDLE), "move");
    }
}
