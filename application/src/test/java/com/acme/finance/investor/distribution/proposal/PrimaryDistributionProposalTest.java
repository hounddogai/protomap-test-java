package com.acme.finance.investor.distribution.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryDistributionProposalTest {
    @Test
    void startsInRequested() {
        PrimaryDistributionProposal item = PrimaryDistributionProposals.newPrimaryDistributionProposal("code-98", "title-973");
        assertEquals(PrimaryDistributionProposalStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PrimaryDistributionProposal item = PrimaryDistributionProposals.newPrimaryDistributionProposal("code-98", "title-973");
        try {
            item.moveTo(PrimaryDistributionProposalStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryDistributionProposalStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PrimaryDistributionProposal item = PrimaryDistributionProposals.newPrimaryDistributionProposal("code-98", "title-973");
        item.setStatus(PrimaryDistributionProposalStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryDistributionProposalStatus.REQUESTED), "move");
    }
}
