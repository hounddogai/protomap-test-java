package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryFundProposalTest {
    @Test
    void startsInCreated() {
        PrimaryFundProposal item = PrimaryFundProposals.newPrimaryFundProposal("code-291", "title-499");
        assertEquals(PrimaryFundProposalStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        PrimaryFundProposal item = PrimaryFundProposals.newPrimaryFundProposal("code-291", "title-499");
        try {
            item.moveTo(PrimaryFundProposalStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryFundProposalStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PrimaryFundProposal item = PrimaryFundProposals.newPrimaryFundProposal("code-291", "title-499");
        item.setStatus(PrimaryFundProposalStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryFundProposalStatus.CREATED), "move");
    }
}
