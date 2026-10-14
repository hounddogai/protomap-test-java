package com.acme.finance.spendctl.spendlimit.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitForecastTest {
    @Test
    void startsInPlanned() {
        SpendLimitForecast item = SpendLimitForecasts.newSpendLimitForecast("code-20", "label-687");
        assertEquals(SpendLimitForecastStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        SpendLimitForecast item = SpendLimitForecasts.newSpendLimitForecast("code-20", "label-687");
        try {
            item.moveTo(SpendLimitForecastStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitForecastStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SpendLimitForecast item = SpendLimitForecasts.newSpendLimitForecast("code-20", "label-687");
        item.setStatus(SpendLimitForecastStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitForecastStatus.PLANNED), "move");
    }
}
