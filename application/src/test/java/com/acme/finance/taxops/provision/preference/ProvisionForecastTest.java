package com.acme.finance.taxops.provision.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionForecastTest {
    @Test
    void startsInRequested() {
        ProvisionForecast item = ProvisionForecasts.newProvisionForecast("code-814", "title-113");
        assertEquals(ProvisionForecastStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        ProvisionForecast item = ProvisionForecasts.newProvisionForecast("code-814", "title-113");
        try {
            item.moveTo(ProvisionForecastStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionForecastStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ProvisionForecast item = ProvisionForecasts.newProvisionForecast("code-814", "title-113");
        item.setStatus(ProvisionForecastStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionForecastStatus.REQUESTED), "move");
    }
}
