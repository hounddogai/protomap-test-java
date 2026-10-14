package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalTaxLotForecastTest {
    @Test
    void startsInRequested() {
        SeasonalTaxLotForecast item = SeasonalTaxLotForecasts.newSeasonalTaxLotForecast("code-447", "title-301");
        assertEquals(SeasonalTaxLotForecastStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        SeasonalTaxLotForecast item = SeasonalTaxLotForecasts.newSeasonalTaxLotForecast("code-447", "title-301");
        try {
            item.moveTo(SeasonalTaxLotForecastStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalTaxLotForecastStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        SeasonalTaxLotForecast item = SeasonalTaxLotForecasts.newSeasonalTaxLotForecast("code-447", "title-301");
        item.setStatus(SeasonalTaxLotForecastStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalTaxLotForecastStatus.REQUESTED), "move");
    }
}
