package com.acme.finance.credit.creditline.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingCreditLineProposalTest {
    @Test
    void startsInDraft() {
        RollingCreditLineProposal item = RollingCreditLineProposals.newRollingCreditLineProposal("code-857", "title-572");
        assertEquals(RollingCreditLineProposalStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        RollingCreditLineProposal item = RollingCreditLineProposals.newRollingCreditLineProposal("code-857", "title-572");
        try {
            item.moveTo(RollingCreditLineProposalStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingCreditLineProposalStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RollingCreditLineProposal item = RollingCreditLineProposals.newRollingCreditLineProposal("code-857", "title-572");
        item.setStatus(RollingCreditLineProposalStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingCreditLineProposalStatus.DRAFT), "move");
    }
}
