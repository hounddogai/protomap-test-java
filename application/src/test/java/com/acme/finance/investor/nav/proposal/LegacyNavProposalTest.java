package com.acme.finance.investor.nav.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyNavProposalTest {
    @Test
    void startsInNew() {
        LegacyNavProposal item = LegacyNavProposals.newLegacyNavProposal("code-774", "label-343");
        assertEquals(LegacyNavProposalStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        LegacyNavProposal item = LegacyNavProposals.newLegacyNavProposal("code-774", "label-343");
        try {
            item.moveTo(LegacyNavProposalStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyNavProposalStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LegacyNavProposal item = LegacyNavProposals.newLegacyNavProposal("code-774", "label-343");
        item.setStatus(LegacyNavProposalStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyNavProposalStatus.NEW), "move");
    }
}
