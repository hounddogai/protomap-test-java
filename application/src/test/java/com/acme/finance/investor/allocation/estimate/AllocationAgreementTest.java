package com.acme.finance.investor.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationAgreementTest {
    @Test
    void startsInIdle() {
        AllocationAgreement item = AllocationAgreements.newAllocationAgreement("code-466", "label-815");
        assertEquals(AllocationAgreementStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        AllocationAgreement item = AllocationAgreements.newAllocationAgreement("code-466", "label-815");
        try {
            item.moveTo(AllocationAgreementStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationAgreementStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AllocationAgreement item = AllocationAgreements.newAllocationAgreement("code-466", "label-815");
        item.setStatus(AllocationAgreementStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationAgreementStatus.IDLE), "move");
    }
}
