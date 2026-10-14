package com.acme.finance.taxops.taxreturn.returnpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedTaxReturnForecastTest {
    @Test
    void startsInCreated() {
        WeightedTaxReturnForecast item = WeightedTaxReturnForecasts.newWeightedTaxReturnForecast("code-99", "label-268");
        assertEquals(WeightedTaxReturnForecastStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        WeightedTaxReturnForecast item = WeightedTaxReturnForecasts.newWeightedTaxReturnForecast("code-99", "label-268");
        try {
            item.moveTo(WeightedTaxReturnForecastStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedTaxReturnForecastStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        WeightedTaxReturnForecast item = WeightedTaxReturnForecasts.newWeightedTaxReturnForecast("code-99", "label-268");
        item.setStatus(WeightedTaxReturnForecastStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedTaxReturnForecastStatus.CREATED), "move");
    }
}
