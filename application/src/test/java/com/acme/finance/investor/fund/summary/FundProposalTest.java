package com.acme.finance.investor.fund.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundProposalTest {
    @Test
    void startsInIdle() {
        FundProposal item = FundProposals.newFundProposal("code-892", "name-770");
        assertEquals(FundProposalStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        FundProposal item = FundProposals.newFundProposal("code-892", "name-770");
        try {
            item.moveTo(FundProposalStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundProposalStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        FundProposal item = FundProposals.newFundProposal("code-892", "name-770");
        item.setStatus(FundProposalStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundProposalStatus.IDLE), "move");
    }
}
