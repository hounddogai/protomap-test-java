package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyCapitalCallForecastTest {
    @Test
    void startsInProposed() {
        LegacyCapitalCallForecast item = LegacyCapitalCallForecasts.newLegacyCapitalCallForecast("code-51", "title-34");
        assertEquals(LegacyCapitalCallForecastStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        LegacyCapitalCallForecast item = LegacyCapitalCallForecasts.newLegacyCapitalCallForecast("code-51", "title-34");
        try {
            item.moveTo(LegacyCapitalCallForecastStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyCapitalCallForecastStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LegacyCapitalCallForecast item = LegacyCapitalCallForecasts.newLegacyCapitalCallForecast("code-51", "title-34");
        item.setStatus(LegacyCapitalCallForecastStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyCapitalCallForecastStatus.PROPOSED), "move");
    }
}
