package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultCommitmentForecastTest {
    @Test
    void startsInIdle() {
        DefaultCommitmentForecast item = DefaultCommitmentForecasts.newDefaultCommitmentForecast("code-652", "title-671");
        assertEquals(DefaultCommitmentForecastStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        DefaultCommitmentForecast item = DefaultCommitmentForecasts.newDefaultCommitmentForecast("code-652", "title-671");
        try {
            item.moveTo(DefaultCommitmentForecastStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultCommitmentForecastStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        DefaultCommitmentForecast item = DefaultCommitmentForecasts.newDefaultCommitmentForecast("code-652", "title-671");
        item.setStatus(DefaultCommitmentForecastStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultCommitmentForecastStatus.IDLE), "move");
    }
}
