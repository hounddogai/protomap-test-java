package com.acme.finance.leasing.renewal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualRenewalForecastTest {
    @Test
    void startsInRequested() {
        ManualRenewalForecast item = ManualRenewalForecasts.newManualRenewalForecast("code-106", "name-526");
        assertEquals(ManualRenewalForecastStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        ManualRenewalForecast item = ManualRenewalForecasts.newManualRenewalForecast("code-106", "name-526");
        try {
            item.moveTo(ManualRenewalForecastStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualRenewalForecastStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ManualRenewalForecast item = ManualRenewalForecasts.newManualRenewalForecast("code-106", "name-526");
        item.setStatus(ManualRenewalForecastStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualRenewalForecastStatus.REQUESTED), "move");
    }
}
