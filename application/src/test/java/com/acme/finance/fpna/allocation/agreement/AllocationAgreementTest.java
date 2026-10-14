package com.acme.finance.fpna.allocation.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationAgreementTest {
    @Test
    void startsInProposed() {
        AllocationAgreement item = AllocationAgreements.newAllocationAgreement("code-13", "name-303");
        assertEquals(AllocationAgreementStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        AllocationAgreement item = AllocationAgreements.newAllocationAgreement("code-13", "name-303");
        try {
            item.moveTo(AllocationAgreementStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationAgreementStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AllocationAgreement item = AllocationAgreements.newAllocationAgreement("code-13", "name-303");
        item.setStatus(AllocationAgreementStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationAgreementStatus.PROPOSED), "move");
    }
}
