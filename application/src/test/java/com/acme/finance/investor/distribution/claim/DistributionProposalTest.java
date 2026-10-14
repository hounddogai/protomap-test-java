package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionProposalTest {
    @Test
    void startsInIdle() {
        DistributionProposal item = DistributionProposals.newDistributionProposal("code-148", "name-114");
        assertEquals(DistributionProposalStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        DistributionProposal item = DistributionProposals.newDistributionProposal("code-148", "name-114");
        try {
            item.moveTo(DistributionProposalStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionProposalStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        DistributionProposal item = DistributionProposals.newDistributionProposal("code-148", "name-114");
        item.setStatus(DistributionProposalStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionProposalStatus.IDLE), "move");
    }
}
