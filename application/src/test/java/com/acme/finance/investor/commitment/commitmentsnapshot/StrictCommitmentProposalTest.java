package com.acme.finance.investor.commitment.commitmentsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictCommitmentProposalTest {
    @Test
    void startsInDraft() {
        StrictCommitmentProposal item = StrictCommitmentProposals.newStrictCommitmentProposal("code-480", "label-932");
        assertEquals(StrictCommitmentProposalStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        StrictCommitmentProposal item = StrictCommitmentProposals.newStrictCommitmentProposal("code-480", "label-932");
        try {
            item.moveTo(StrictCommitmentProposalStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictCommitmentProposalStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        StrictCommitmentProposal item = StrictCommitmentProposals.newStrictCommitmentProposal("code-480", "label-932");
        item.setStatus(StrictCommitmentProposalStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictCommitmentProposalStatus.DRAFT), "move");
    }
}
