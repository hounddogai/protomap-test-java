package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceAllocationTest {
    @Test
    void startsInProposed() {
        StandalonePriceAllocation item = StandalonePriceAllocations.newStandalonePriceAllocation("code-821", "label-380");
        assertEquals(StandalonePriceAllocationStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        StandalonePriceAllocation item = StandalonePriceAllocations.newStandalonePriceAllocation("code-821", "label-380");
        try {
            item.moveTo(StandalonePriceAllocationStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceAllocationStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        StandalonePriceAllocation item = StandalonePriceAllocations.newStandalonePriceAllocation("code-821", "label-380");
        item.setStatus(StandalonePriceAllocationStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceAllocationStatus.PROPOSED), "move");
    }
}
