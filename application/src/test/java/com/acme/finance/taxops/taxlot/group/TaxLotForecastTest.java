package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotForecastTest {
    @Test
    void startsInDraft() {
        TaxLotForecast item = TaxLotForecasts.newTaxLotForecast("code-172", "title-774");
        assertEquals(TaxLotForecastStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        TaxLotForecast item = TaxLotForecasts.newTaxLotForecast("code-172", "title-774");
        try {
            item.moveTo(TaxLotForecastStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotForecastStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        TaxLotForecast item = TaxLotForecasts.newTaxLotForecast("code-172", "title-774");
        item.setStatus(TaxLotForecastStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotForecastStatus.DRAFT), "move");
    }
}
