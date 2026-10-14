package com.acme.finance.investor.commitment.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentProposalTest {
    @Test
    void startsInRequested() {
        CommitmentProposal item = CommitmentProposals.newCommitmentProposal("code-748", "title-943");
        assertEquals(CommitmentProposalStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        CommitmentProposal item = CommitmentProposals.newCommitmentProposal("code-748", "title-943");
        try {
            item.moveTo(CommitmentProposalStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentProposalStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CommitmentProposal item = CommitmentProposals.newCommitmentProposal("code-748", "title-943");
        item.setStatus(CommitmentProposalStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentProposalStatus.REQUESTED), "move");
    }
}
