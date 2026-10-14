package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnForecastTest {
    @Test
    void startsInRequested() {
        StatutoryReturnForecast item = StatutoryReturnForecasts.newStatutoryReturnForecast("code-509", "title-911");
        assertEquals(StatutoryReturnForecastStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        StatutoryReturnForecast item = StatutoryReturnForecasts.newStatutoryReturnForecast("code-509", "title-911");
        try {
            item.moveTo(StatutoryReturnForecastStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnForecastStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        StatutoryReturnForecast item = StatutoryReturnForecasts.newStatutoryReturnForecast("code-509", "title-911");
        item.setStatus(StatutoryReturnForecastStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnForecastStatus.REQUESTED), "move");
    }
}
