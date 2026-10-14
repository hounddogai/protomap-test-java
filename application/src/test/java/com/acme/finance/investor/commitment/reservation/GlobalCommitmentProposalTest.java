package com.acme.finance.investor.commitment.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalCommitmentProposalTest {
    @Test
    void startsInPlanned() {
        GlobalCommitmentProposal item = GlobalCommitmentProposals.newGlobalCommitmentProposal("code-134", "title-119");
        assertEquals(GlobalCommitmentProposalStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        GlobalCommitmentProposal item = GlobalCommitmentProposals.newGlobalCommitmentProposal("code-134", "title-119");
        try {
            item.moveTo(GlobalCommitmentProposalStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalCommitmentProposalStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        GlobalCommitmentProposal item = GlobalCommitmentProposals.newGlobalCommitmentProposal("code-134", "title-119");
        item.setStatus(GlobalCommitmentProposalStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalCommitmentProposalStatus.PLANNED), "move");
    }
}
