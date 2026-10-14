package com.acme.finance.investor.allocation.allocationvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackAllocationForecastTest {
    @Test
    void startsInRequested() {
        FallbackAllocationForecast item = FallbackAllocationForecasts.newFallbackAllocationForecast("code-402", "title-194");
        assertEquals(FallbackAllocationForecastStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        FallbackAllocationForecast item = FallbackAllocationForecasts.newFallbackAllocationForecast("code-402", "title-194");
        try {
            item.moveTo(FallbackAllocationForecastStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackAllocationForecastStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FallbackAllocationForecast item = FallbackAllocationForecasts.newFallbackAllocationForecast("code-402", "title-194");
        item.setStatus(FallbackAllocationForecastStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackAllocationForecastStatus.REQUESTED), "move");
    }
}
