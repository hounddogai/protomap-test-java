package com.acme.finance.cashmgmt.forecast.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastProposalTest {
    @Test
    void startsInNew() {
        ForecastProposal item = ForecastProposals.newForecastProposal("code-49", "label-734");
        assertEquals(ForecastProposalStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ForecastProposal item = ForecastProposals.newForecastProposal("code-49", "label-734");
        try {
            item.moveTo(ForecastProposalStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastProposalStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ForecastProposal item = ForecastProposals.newForecastProposal("code-49", "label-734");
        item.setStatus(ForecastProposalStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastProposalStatus.NEW), "move");
    }
}
