package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingConsolidationAllocationTest {
    @Test
    void startsInCreated() {
        PendingConsolidationAllocation item = PendingConsolidationAllocations.newPendingConsolidationAllocation("code-291", "label-749");
        assertEquals(PendingConsolidationAllocationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        PendingConsolidationAllocation item = PendingConsolidationAllocations.newPendingConsolidationAllocation("code-291", "label-749");
        try {
            item.moveTo(PendingConsolidationAllocationStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingConsolidationAllocationStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PendingConsolidationAllocation item = PendingConsolidationAllocations.newPendingConsolidationAllocation("code-291", "label-749");
        item.setStatus(PendingConsolidationAllocationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingConsolidationAllocationStatus.CREATED), "move");
    }
}
