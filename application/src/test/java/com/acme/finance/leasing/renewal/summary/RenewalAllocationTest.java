package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalAllocationTest {
    @Test
    void startsInCreated() {
        RenewalAllocation item = RenewalAllocations.newRenewalAllocation("code-601", "title-961");
        assertEquals(RenewalAllocationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RenewalAllocation item = RenewalAllocations.newRenewalAllocation("code-601", "title-961");
        try {
            item.moveTo(RenewalAllocationStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalAllocationStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RenewalAllocation item = RenewalAllocations.newRenewalAllocation("code-601", "title-961");
        item.setStatus(RenewalAllocationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalAllocationStatus.CREATED), "move");
    }
}
