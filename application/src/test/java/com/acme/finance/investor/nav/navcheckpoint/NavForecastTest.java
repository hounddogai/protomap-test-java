package com.acme.finance.investor.nav.navcheckpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavForecastTest {
    @Test
    void startsInPlanned() {
        NavForecast item = NavForecasts.newNavForecast("code-834", "label-435");
        assertEquals(NavForecastStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        NavForecast item = NavForecasts.newNavForecast("code-834", "label-435");
        try {
            item.moveTo(NavForecastStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavForecastStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        NavForecast item = NavForecasts.newNavForecast("code-834", "label-435");
        item.setStatus(NavForecastStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavForecastStatus.PLANNED), "move");
    }
}
