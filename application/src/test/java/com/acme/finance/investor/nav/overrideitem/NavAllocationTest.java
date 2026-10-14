package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavAllocationTest {
    @Test
    void startsInPlanned() {
        NavAllocation item = NavAllocations.newNavAllocation("code-801", "label-98");
        assertEquals(NavAllocationStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        NavAllocation item = NavAllocations.newNavAllocation("code-801", "label-98");
        try {
            item.moveTo(NavAllocationStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavAllocationStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        NavAllocation item = NavAllocations.newNavAllocation("code-801", "label-98");
        item.setStatus(NavAllocationStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavAllocationStatus.PLANNED), "move");
    }
}
