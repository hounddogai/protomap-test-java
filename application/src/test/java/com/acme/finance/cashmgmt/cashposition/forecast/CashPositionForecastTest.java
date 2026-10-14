package com.acme.finance.cashmgmt.cashposition.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionForecastTest {
    @Test
    void startsInNew() {
        CashPositionForecast item = CashPositionForecasts.newCashPositionForecast("code-517", "title-667");
        assertEquals(CashPositionForecastStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        CashPositionForecast item = CashPositionForecasts.newCashPositionForecast("code-517", "title-667");
        try {
            item.moveTo(CashPositionForecastStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionForecastStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CashPositionForecast item = CashPositionForecasts.newCashPositionForecast("code-517", "title-667");
        item.setStatus(CashPositionForecastStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionForecastStatus.NEW), "move");
    }
}
