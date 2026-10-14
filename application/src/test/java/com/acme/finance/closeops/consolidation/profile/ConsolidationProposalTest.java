package com.acme.finance.closeops.consolidation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationProposalTest {
    @Test
    void startsInProposed() {
        ConsolidationProposal item = ConsolidationProposals.newConsolidationProposal("code-266", "label-678");
        assertEquals(ConsolidationProposalStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ConsolidationProposal item = ConsolidationProposals.newConsolidationProposal("code-266", "label-678");
        try {
            item.moveTo(ConsolidationProposalStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationProposalStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ConsolidationProposal item = ConsolidationProposals.newConsolidationProposal("code-266", "label-678");
        item.setStatus(ConsolidationProposalStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationProposalStatus.PROPOSED), "move");
    }
}
