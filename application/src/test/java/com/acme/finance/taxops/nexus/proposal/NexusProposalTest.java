package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusProposalTest {
    @Test
    void startsInPlanned() {
        NexusProposal item = NexusProposals.newNexusProposal("code-846", "title-26");
        assertEquals(NexusProposalStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        NexusProposal item = NexusProposals.newNexusProposal("code-846", "title-26");
        try {
            item.moveTo(NexusProposalStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusProposalStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        NexusProposal item = NexusProposals.newNexusProposal("code-846", "title-26");
        item.setStatus(NexusProposalStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusProposalStatus.PLANNED), "move");
    }
}
