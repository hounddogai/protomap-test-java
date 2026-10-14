package com.acme.finance.fpna.allocation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationProfileTest {
    @Test
    void startsInRequested() {
        AllocationProfile item = AllocationProfiles.newAllocationProfile("code-544", "label-610");
        assertEquals(AllocationProfileStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        AllocationProfile item = AllocationProfiles.newAllocationProfile("code-544", "label-610");
        try {
            item.moveTo(AllocationProfileStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationProfileStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AllocationProfile item = AllocationProfiles.newAllocationProfile("code-544", "label-610");
        item.setStatus(AllocationProfileStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationProfileStatus.REQUESTED), "move");
    }
}
