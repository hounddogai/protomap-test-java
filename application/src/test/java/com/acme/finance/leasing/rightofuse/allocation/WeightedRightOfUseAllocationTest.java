package com.acme.finance.leasing.rightofuse.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedRightOfUseAllocationTest {
    @Test
    void startsInNew() {
        WeightedRightOfUseAllocation item = WeightedRightOfUseAllocations.newWeightedRightOfUseAllocation("code-665", "label-484");
        assertEquals(WeightedRightOfUseAllocationStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        WeightedRightOfUseAllocation item = WeightedRightOfUseAllocations.newWeightedRightOfUseAllocation("code-665", "label-484");
        try {
            item.moveTo(WeightedRightOfUseAllocationStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedRightOfUseAllocationStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WeightedRightOfUseAllocation item = WeightedRightOfUseAllocations.newWeightedRightOfUseAllocation("code-665", "label-484");
        item.setStatus(WeightedRightOfUseAllocationStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedRightOfUseAllocationStatus.NEW), "move");
    }
}
