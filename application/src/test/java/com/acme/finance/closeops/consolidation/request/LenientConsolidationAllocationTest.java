package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientConsolidationAllocationTest {
    @Test
    void startsInOpen() {
        LenientConsolidationAllocation item = LenientConsolidationAllocations.newLenientConsolidationAllocation("code-822", "name-99");
        assertEquals(LenientConsolidationAllocationStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        LenientConsolidationAllocation item = LenientConsolidationAllocations.newLenientConsolidationAllocation("code-822", "name-99");
        try {
            item.moveTo(LenientConsolidationAllocationStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientConsolidationAllocationStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LenientConsolidationAllocation item = LenientConsolidationAllocations.newLenientConsolidationAllocation("code-822", "name-99");
        item.setStatus(LenientConsolidationAllocationStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientConsolidationAllocationStatus.OPEN), "move");
    }
}
