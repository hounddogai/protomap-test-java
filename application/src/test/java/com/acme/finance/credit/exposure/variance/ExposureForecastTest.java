package com.acme.finance.credit.exposure.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureForecastTest {
    @Test
    void startsInIdle() {
        ExposureForecast item = ExposureForecasts.newExposureForecast("code-15", "name-209");
        assertEquals(ExposureForecastStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ExposureForecast item = ExposureForecasts.newExposureForecast("code-15", "name-209");
        try {
            item.moveTo(ExposureForecastStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ExposureForecastStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ExposureForecast item = ExposureForecasts.newExposureForecast("code-15", "name-209");
        item.setStatus(ExposureForecastStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ExposureForecastStatus.IDLE), "move");
    }
}
