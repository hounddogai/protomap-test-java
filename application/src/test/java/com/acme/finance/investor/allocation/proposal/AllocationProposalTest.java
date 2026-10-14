package com.acme.finance.investor.allocation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationProposalTest {
    @Test
    void startsInIdle() {
        AllocationProposal item = AllocationProposals.newAllocationProposal("code-177", "name-666");
        assertEquals(AllocationProposalStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        AllocationProposal item = AllocationProposals.newAllocationProposal("code-177", "name-666");
        try {
            item.moveTo(AllocationProposalStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationProposalStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AllocationProposal item = AllocationProposals.newAllocationProposal("code-177", "name-666");
        item.setStatus(AllocationProposalStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationProposalStatus.IDLE), "move");
    }
}
