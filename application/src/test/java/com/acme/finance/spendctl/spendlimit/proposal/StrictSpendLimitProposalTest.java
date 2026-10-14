package com.acme.finance.spendctl.spendlimit.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictSpendLimitProposalTest {
    @Test
    void startsInProposed() {
        StrictSpendLimitProposal item = StrictSpendLimitProposals.newStrictSpendLimitProposal("code-265", "title-889");
        assertEquals(StrictSpendLimitProposalStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        StrictSpendLimitProposal item = StrictSpendLimitProposals.newStrictSpendLimitProposal("code-265", "title-889");
        try {
            item.moveTo(StrictSpendLimitProposalStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictSpendLimitProposalStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        StrictSpendLimitProposal item = StrictSpendLimitProposals.newStrictSpendLimitProposal("code-265", "title-889");
        item.setStatus(StrictSpendLimitProposalStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictSpendLimitProposalStatus.PROPOSED), "move");
    }
}
