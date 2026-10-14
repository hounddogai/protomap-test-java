package com.acme.finance.fpna.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationRollupTest {
    @Test
    void startsInRequested() {
        AllocationRollup item = AllocationRollups.newAllocationRollup("code-851", "name-769");
        assertEquals(AllocationRollupStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        AllocationRollup item = AllocationRollups.newAllocationRollup("code-851", "name-769");
        try {
            item.moveTo(AllocationRollupStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationRollupStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AllocationRollup item = AllocationRollups.newAllocationRollup("code-851", "name-769");
        item.setStatus(AllocationRollupStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationRollupStatus.REQUESTED), "move");
    }
}
