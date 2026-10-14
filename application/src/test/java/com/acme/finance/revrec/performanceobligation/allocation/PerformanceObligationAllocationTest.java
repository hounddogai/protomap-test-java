package com.acme.finance.revrec.performanceobligation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationAllocationTest {
    @Test
    void startsInDraft() {
        PerformanceObligationAllocation item = PerformanceObligationAllocations.newPerformanceObligationAllocation("code-230", "name-769");
        assertEquals(PerformanceObligationAllocationStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        PerformanceObligationAllocation item = PerformanceObligationAllocations.newPerformanceObligationAllocation("code-230", "name-769");
        try {
            item.moveTo(PerformanceObligationAllocationStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PerformanceObligationAllocationStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PerformanceObligationAllocation item = PerformanceObligationAllocations.newPerformanceObligationAllocation("code-230", "name-769");
        item.setStatus(PerformanceObligationAllocationStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PerformanceObligationAllocationStatus.DRAFT), "move");
    }
}
