package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationVarianceTest {
    @Test
    void startsInProposed() {
        AllocationVariance item = AllocationVariances.newAllocationVariance("code-688", "title-388");
        assertEquals(AllocationVarianceStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        AllocationVariance item = AllocationVariances.newAllocationVariance("code-688", "title-388");
        try {
            item.moveTo(AllocationVarianceStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationVarianceStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AllocationVariance item = AllocationVariances.newAllocationVariance("code-688", "title-388");
        item.setStatus(AllocationVarianceStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationVarianceStatus.PROPOSED), "move");
    }
}
