package com.acme.finance.investor.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationProfileTest {
    @Test
    void startsInCreated() {
        AllocationProfile item = AllocationProfiles.newAllocationProfile("code-27", "name-768");
        assertEquals(AllocationProfileStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        AllocationProfile item = AllocationProfiles.newAllocationProfile("code-27", "name-768");
        try {
            item.moveTo(AllocationProfileStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationProfileStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AllocationProfile item = AllocationProfiles.newAllocationProfile("code-27", "name-768");
        item.setStatus(AllocationProfileStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationProfileStatus.CREATED), "move");
    }
}
