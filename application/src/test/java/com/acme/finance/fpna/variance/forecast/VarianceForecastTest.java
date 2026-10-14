package com.acme.finance.fpna.variance.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceForecastTest {
    @Test
    void startsInNew() {
        VarianceForecast item = VarianceForecasts.newVarianceForecast("code-168", "label-800");
        assertEquals(VarianceForecastStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        VarianceForecast item = VarianceForecasts.newVarianceForecast("code-168", "label-800");
        try {
            item.moveTo(VarianceForecastStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceForecastStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        VarianceForecast item = VarianceForecasts.newVarianceForecast("code-168", "label-800");
        item.setStatus(VarianceForecastStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceForecastStatus.NEW), "move");
    }
}
