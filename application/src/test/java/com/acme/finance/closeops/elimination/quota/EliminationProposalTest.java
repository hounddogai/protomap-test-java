package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationProposalTest {
    @Test
    void startsInPlanned() {
        EliminationProposal item = EliminationProposals.newEliminationProposal("code-447", "name-478");
        assertEquals(EliminationProposalStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        EliminationProposal item = EliminationProposals.newEliminationProposal("code-447", "name-478");
        try {
            item.moveTo(EliminationProposalStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationProposalStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        EliminationProposal item = EliminationProposals.newEliminationProposal("code-447", "name-478");
        item.setStatus(EliminationProposalStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationProposalStatus.PLANNED), "move");
    }
}
