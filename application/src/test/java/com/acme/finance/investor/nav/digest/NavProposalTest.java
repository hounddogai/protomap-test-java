package com.acme.finance.investor.nav.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavProposalTest {
    @Test
    void startsInRequested() {
        NavProposal item = NavProposals.newNavProposal("code-53", "title-411");
        assertEquals(NavProposalStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        NavProposal item = NavProposals.newNavProposal("code-53", "title-411");
        try {
            item.moveTo(NavProposalStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavProposalStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        NavProposal item = NavProposals.newNavProposal("code-53", "title-411");
        item.setStatus(NavProposalStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavProposalStatus.REQUESTED), "move");
    }
}
