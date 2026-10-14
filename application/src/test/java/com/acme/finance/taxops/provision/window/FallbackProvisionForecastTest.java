package com.acme.finance.taxops.provision.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackProvisionForecastTest {
    @Test
    void startsInPlanned() {
        FallbackProvisionForecast item = FallbackProvisionForecasts.newFallbackProvisionForecast("code-675", "name-900");
        assertEquals(FallbackProvisionForecastStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        FallbackProvisionForecast item = FallbackProvisionForecasts.newFallbackProvisionForecast("code-675", "name-900");
        try {
            item.moveTo(FallbackProvisionForecastStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackProvisionForecastStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FallbackProvisionForecast item = FallbackProvisionForecasts.newFallbackProvisionForecast("code-675", "name-900");
        item.setStatus(FallbackProvisionForecastStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackProvisionForecastStatus.PLANNED), "move");
    }
}
