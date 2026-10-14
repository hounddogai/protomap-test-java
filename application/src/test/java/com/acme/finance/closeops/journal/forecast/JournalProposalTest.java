package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalProposalTest {
    @Test
    void startsInIdle() {
        JournalProposal item = JournalProposals.newJournalProposal("code-890", "title-934");
        assertEquals(JournalProposalStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        JournalProposal item = JournalProposals.newJournalProposal("code-890", "title-934");
        try {
            item.moveTo(JournalProposalStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(JournalProposalStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        JournalProposal item = JournalProposals.newJournalProposal("code-890", "title-934");
        item.setStatus(JournalProposalStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(JournalProposalStatus.IDLE), "move");
    }
}
