package com.acme.finance.closeops.consolidation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledConsolidationAllocationTest {
    @Test
    void startsInNew() {
        ScheduledConsolidationAllocation item = ScheduledConsolidationAllocations.newScheduledConsolidationAllocation("code-673", "name-528");
        assertEquals(ScheduledConsolidationAllocationStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        ScheduledConsolidationAllocation item = ScheduledConsolidationAllocations.newScheduledConsolidationAllocation("code-673", "name-528");
        try {
            item.moveTo(ScheduledConsolidationAllocationStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledConsolidationAllocationStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ScheduledConsolidationAllocation item = ScheduledConsolidationAllocations.newScheduledConsolidationAllocation("code-673", "name-528");
        item.setStatus(ScheduledConsolidationAllocationStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledConsolidationAllocationStatus.NEW), "move");
    }
}
