package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallForecastTest {
    @Test
    void startsInProposed() {
        CapitalCallForecast item = CapitalCallForecasts.newCapitalCallForecast("code-705", "label-381");
        assertEquals(CapitalCallForecastStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        CapitalCallForecast item = CapitalCallForecasts.newCapitalCallForecast("code-705", "label-381");
        try {
            item.moveTo(CapitalCallForecastStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallForecastStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CapitalCallForecast item = CapitalCallForecasts.newCapitalCallForecast("code-705", "label-381");
        item.setStatus(CapitalCallForecastStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallForecastStatus.PROPOSED), "move");
    }
}
