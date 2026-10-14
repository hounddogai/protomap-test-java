package com.acme.finance.closeops.consolidation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationAllocationTest {
    @Test
    void startsInCreated() {
        ConsolidationAllocation item = ConsolidationAllocations.newConsolidationAllocation("code-125", "title-876");
        assertEquals(ConsolidationAllocationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ConsolidationAllocation item = ConsolidationAllocations.newConsolidationAllocation("code-125", "title-876");
        try {
            item.moveTo(ConsolidationAllocationStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationAllocationStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ConsolidationAllocation item = ConsolidationAllocations.newConsolidationAllocation("code-125", "title-876");
        item.setStatus(ConsolidationAllocationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationAllocationStatus.CREATED), "move");
    }
}
