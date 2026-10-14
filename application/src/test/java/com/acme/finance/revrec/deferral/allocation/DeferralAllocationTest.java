package com.acme.finance.revrec.deferral.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralAllocationTest {
    @Test
    void startsInCreated() {
        DeferralAllocation item = DeferralAllocations.newDeferralAllocation("code-205", "title-540");
        assertEquals(DeferralAllocationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        DeferralAllocation item = DeferralAllocations.newDeferralAllocation("code-205", "title-540");
        try {
            item.moveTo(DeferralAllocationStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralAllocationStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DeferralAllocation item = DeferralAllocations.newDeferralAllocation("code-205", "title-540");
        item.setStatus(DeferralAllocationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralAllocationStatus.CREATED), "move");
    }
}
