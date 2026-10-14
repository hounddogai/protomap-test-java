package com.acme.finance.cashmgmt.sweep.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictSweepProposalTest {
    @Test
    void startsInNew() {
        StrictSweepProposal item = StrictSweepProposals.newStrictSweepProposal("code-539", "title-361");
        assertEquals(StrictSweepProposalStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        StrictSweepProposal item = StrictSweepProposals.newStrictSweepProposal("code-539", "title-361");
        try {
            item.moveTo(StrictSweepProposalStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictSweepProposalStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        StrictSweepProposal item = StrictSweepProposals.newStrictSweepProposal("code-539", "title-361");
        item.setStatus(StrictSweepProposalStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictSweepProposalStatus.NEW), "move");
    }
}
