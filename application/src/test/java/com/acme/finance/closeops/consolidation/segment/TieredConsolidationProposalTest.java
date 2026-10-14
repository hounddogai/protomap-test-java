package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredConsolidationProposalTest {
    @Test
    void startsInProposed() {
        TieredConsolidationProposal item = TieredConsolidationProposals.newTieredConsolidationProposal("code-853", "name-608");
        assertEquals(TieredConsolidationProposalStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        TieredConsolidationProposal item = TieredConsolidationProposals.newTieredConsolidationProposal("code-853", "name-608");
        try {
            item.moveTo(TieredConsolidationProposalStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredConsolidationProposalStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        TieredConsolidationProposal item = TieredConsolidationProposals.newTieredConsolidationProposal("code-853", "name-608");
        item.setStatus(TieredConsolidationProposalStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredConsolidationProposalStatus.PROPOSED), "move");
    }
}
