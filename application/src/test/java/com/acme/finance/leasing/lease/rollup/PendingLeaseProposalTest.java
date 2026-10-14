package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingLeaseProposalTest {
    @Test
    void startsInNew() {
        PendingLeaseProposal item = PendingLeaseProposals.newPendingLeaseProposal("code-61", "title-51");
        assertEquals(PendingLeaseProposalStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        PendingLeaseProposal item = PendingLeaseProposals.newPendingLeaseProposal("code-61", "title-51");
        try {
            item.moveTo(PendingLeaseProposalStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingLeaseProposalStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PendingLeaseProposal item = PendingLeaseProposals.newPendingLeaseProposal("code-61", "title-51");
        item.setStatus(PendingLeaseProposalStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingLeaseProposalStatus.NEW), "move");
    }
}
