package com.acme.finance.cashmgmt.pool.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolAllocationTest {
    @Test
    void startsInProposed() {
        PoolAllocation item = PoolAllocations.newPoolAllocation("code-676", "title-312");
        assertEquals(PoolAllocationStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PoolAllocation item = PoolAllocations.newPoolAllocation("code-676", "title-312");
        try {
            item.moveTo(PoolAllocationStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolAllocationStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PoolAllocation item = PoolAllocations.newPoolAllocation("code-676", "title-312");
        item.setStatus(PoolAllocationStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolAllocationStatus.PROPOSED), "move");
    }
}
