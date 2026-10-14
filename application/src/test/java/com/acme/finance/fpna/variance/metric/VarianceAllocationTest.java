package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceAllocationTest {
    @Test
    void startsInNew() {
        VarianceAllocation item = VarianceAllocations.newVarianceAllocation("code-550", "name-152");
        assertEquals(VarianceAllocationStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        VarianceAllocation item = VarianceAllocations.newVarianceAllocation("code-550", "name-152");
        try {
            item.moveTo(VarianceAllocationStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceAllocationStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        VarianceAllocation item = VarianceAllocations.newVarianceAllocation("code-550", "name-152");
        item.setStatus(VarianceAllocationStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceAllocationStatus.NEW), "move");
    }
}
