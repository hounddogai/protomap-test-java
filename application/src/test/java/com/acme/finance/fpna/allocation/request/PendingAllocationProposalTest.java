package com.acme.finance.fpna.allocation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingAllocationProposalTest {
    @Test
    void startsInCreated() {
        PendingAllocationProposal item = PendingAllocationProposals.newPendingAllocationProposal("code-380", "title-970");
        assertEquals(PendingAllocationProposalStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        PendingAllocationProposal item = PendingAllocationProposals.newPendingAllocationProposal("code-380", "title-970");
        try {
            item.moveTo(PendingAllocationProposalStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingAllocationProposalStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PendingAllocationProposal item = PendingAllocationProposals.newPendingAllocationProposal("code-380", "title-970");
        item.setStatus(PendingAllocationProposalStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingAllocationProposalStatus.CREATED), "move");
    }
}
