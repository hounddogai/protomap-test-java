package com.acme.finance.investor.commitment.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentForecastTest {
    @Test
    void startsInIdle() {
        CommitmentForecast item = CommitmentForecasts.newCommitmentForecast("code-243", "label-629");
        assertEquals(CommitmentForecastStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        CommitmentForecast item = CommitmentForecasts.newCommitmentForecast("code-243", "label-629");
        try {
            item.moveTo(CommitmentForecastStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentForecastStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CommitmentForecast item = CommitmentForecasts.newCommitmentForecast("code-243", "label-629");
        item.setStatus(CommitmentForecastStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentForecastStatus.IDLE), "move");
    }
}
