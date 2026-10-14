package com.acme.finance.investor.nav.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredNavProposalTest {
    @Test
    void startsInDraft() {
        TieredNavProposal item = TieredNavProposals.newTieredNavProposal("code-728", "name-901");
        assertEquals(TieredNavProposalStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        TieredNavProposal item = TieredNavProposals.newTieredNavProposal("code-728", "name-901");
        try {
            item.moveTo(TieredNavProposalStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredNavProposalStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        TieredNavProposal item = TieredNavProposals.newTieredNavProposal("code-728", "name-901");
        item.setStatus(TieredNavProposalStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredNavProposalStatus.DRAFT), "move");
    }
}
