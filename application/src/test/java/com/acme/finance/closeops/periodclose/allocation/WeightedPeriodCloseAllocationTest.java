package com.acme.finance.closeops.periodclose.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPeriodCloseAllocationTest {
    @Test
    void startsInNew() {
        WeightedPeriodCloseAllocation item = WeightedPeriodCloseAllocations.newWeightedPeriodCloseAllocation("code-224", "label-424");
        assertEquals(WeightedPeriodCloseAllocationStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        WeightedPeriodCloseAllocation item = WeightedPeriodCloseAllocations.newWeightedPeriodCloseAllocation("code-224", "label-424");
        try {
            item.moveTo(WeightedPeriodCloseAllocationStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedPeriodCloseAllocationStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WeightedPeriodCloseAllocation item = WeightedPeriodCloseAllocations.newWeightedPeriodCloseAllocation("code-224", "label-424");
        item.setStatus(WeightedPeriodCloseAllocationStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedPeriodCloseAllocationStatus.NEW), "move");
    }
}
