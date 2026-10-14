package com.acme.finance.fpna.planversion.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPlanVersionForecastTest {
    @Test
    void startsInRequested() {
        ManualPlanVersionForecast item = ManualPlanVersionForecasts.newManualPlanVersionForecast("code-827", "title-381");
        assertEquals(ManualPlanVersionForecastStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ManualPlanVersionForecast item = ManualPlanVersionForecasts.newManualPlanVersionForecast("code-827", "title-381");
        try {
            item.moveTo(ManualPlanVersionForecastStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualPlanVersionForecastStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ManualPlanVersionForecast item = ManualPlanVersionForecasts.newManualPlanVersionForecast("code-827", "title-381");
        item.setStatus(ManualPlanVersionForecastStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualPlanVersionForecastStatus.REQUESTED), "move");
    }
}
