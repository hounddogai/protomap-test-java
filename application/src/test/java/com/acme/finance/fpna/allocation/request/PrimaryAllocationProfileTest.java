package com.acme.finance.fpna.allocation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryAllocationProfileTest {
    @Test
    void startsInCreated() {
        PrimaryAllocationProfile item = PrimaryAllocationProfiles.newPrimaryAllocationProfile("code-111", "title-556");
        assertEquals(PrimaryAllocationProfileStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        PrimaryAllocationProfile item = PrimaryAllocationProfiles.newPrimaryAllocationProfile("code-111", "title-556");
        try {
            item.moveTo(PrimaryAllocationProfileStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryAllocationProfileStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PrimaryAllocationProfile item = PrimaryAllocationProfiles.newPrimaryAllocationProfile("code-111", "title-556");
        item.setStatus(PrimaryAllocationProfileStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryAllocationProfileStatus.CREATED), "move");
    }
}
