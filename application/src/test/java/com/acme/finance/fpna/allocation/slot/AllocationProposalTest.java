package com.acme.finance.fpna.allocation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationProposalTest {
    @Test
    void startsInRequested() {
        AllocationProposal item = AllocationProposals.newAllocationProposal("code-810", "name-154");
        assertEquals(AllocationProposalStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        AllocationProposal item = AllocationProposals.newAllocationProposal("code-810", "name-154");
        try {
            item.moveTo(AllocationProposalStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationProposalStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AllocationProposal item = AllocationProposals.newAllocationProposal("code-810", "name-154");
        item.setStatus(AllocationProposalStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationProposalStatus.REQUESTED), "move");
    }
}
