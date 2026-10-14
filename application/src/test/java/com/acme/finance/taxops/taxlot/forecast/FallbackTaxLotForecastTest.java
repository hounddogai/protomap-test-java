package com.acme.finance.taxops.taxlot.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackTaxLotForecastTest {
    @Test
    void startsInDraft() {
        FallbackTaxLotForecast item = FallbackTaxLotForecasts.newFallbackTaxLotForecast("code-316", "title-89");
        assertEquals(FallbackTaxLotForecastStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        FallbackTaxLotForecast item = FallbackTaxLotForecasts.newFallbackTaxLotForecast("code-316", "title-89");
        try {
            item.moveTo(FallbackTaxLotForecastStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackTaxLotForecastStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        FallbackTaxLotForecast item = FallbackTaxLotForecasts.newFallbackTaxLotForecast("code-316", "title-89");
        item.setStatus(FallbackTaxLotForecastStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackTaxLotForecastStatus.DRAFT), "move");
    }
}
