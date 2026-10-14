package com.acme.finance.investor.distribution.distributionsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingDistributionProposalTest {
    @Test
    void startsInIdle() {
        PendingDistributionProposal item = PendingDistributionProposals.newPendingDistributionProposal("code-691", "title-821");
        assertEquals(PendingDistributionProposalStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        PendingDistributionProposal item = PendingDistributionProposals.newPendingDistributionProposal("code-691", "title-821");
        try {
            item.moveTo(PendingDistributionProposalStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingDistributionProposalStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PendingDistributionProposal item = PendingDistributionProposals.newPendingDistributionProposal("code-691", "title-821");
        item.setStatus(PendingDistributionProposalStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingDistributionProposalStatus.IDLE), "move");
    }
}
