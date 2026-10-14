package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationClaimTest {
    @Test
    void startsInIdle() {
        AllocationClaim item = AllocationClaims.newAllocationClaim("code-796", "label-579");
        assertEquals(AllocationClaimStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        AllocationClaim item = AllocationClaims.newAllocationClaim("code-796", "label-579");
        try {
            item.moveTo(AllocationClaimStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationClaimStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AllocationClaim item = AllocationClaims.newAllocationClaim("code-796", "label-579");
        item.setStatus(AllocationClaimStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationClaimStatus.IDLE), "move");
    }
}
