package com.acme.finance.leasing.lease.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseAllocationTest {
    @Test
    void startsInProposed() {
        LeaseAllocation item = LeaseAllocations.newLeaseAllocation("code-742", "label-571");
        assertEquals(LeaseAllocationStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        LeaseAllocation item = LeaseAllocations.newLeaseAllocation("code-742", "label-571");
        try {
            item.moveTo(LeaseAllocationStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseAllocationStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LeaseAllocation item = LeaseAllocations.newLeaseAllocation("code-742", "label-571");
        item.setStatus(LeaseAllocationStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseAllocationStatus.PROPOSED), "move");
    }
}
