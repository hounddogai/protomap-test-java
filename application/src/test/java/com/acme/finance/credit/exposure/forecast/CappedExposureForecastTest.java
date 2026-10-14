package com.acme.finance.credit.exposure.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedExposureForecastTest {
    @Test
    void startsInDraft() {
        CappedExposureForecast item = CappedExposureForecasts.newCappedExposureForecast("code-694", "label-861");
        assertEquals(CappedExposureForecastStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        CappedExposureForecast item = CappedExposureForecasts.newCappedExposureForecast("code-694", "label-861");
        try {
            item.moveTo(CappedExposureForecastStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedExposureForecastStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CappedExposureForecast item = CappedExposureForecasts.newCappedExposureForecast("code-694", "label-861");
        item.setStatus(CappedExposureForecastStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedExposureForecastStatus.DRAFT), "move");
    }
}
