package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyCovenantForecastTest {
    @Test
    void startsInDraft() {
        LegacyCovenantForecast item = LegacyCovenantForecasts.newLegacyCovenantForecast("code-609", "title-882");
        assertEquals(LegacyCovenantForecastStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        LegacyCovenantForecast item = LegacyCovenantForecasts.newLegacyCovenantForecast("code-609", "title-882");
        try {
            item.moveTo(LegacyCovenantForecastStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyCovenantForecastStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LegacyCovenantForecast item = LegacyCovenantForecasts.newLegacyCovenantForecast("code-609", "title-882");
        item.setStatus(LegacyCovenantForecastStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyCovenantForecastStatus.DRAFT), "move");
    }
}
