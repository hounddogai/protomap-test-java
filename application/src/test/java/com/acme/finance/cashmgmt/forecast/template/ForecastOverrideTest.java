package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastOverrideTest {
    @Test
    void startsInPlanned() {
        ForecastOverride item = ForecastOverrides.newForecastOverride("code-978", "name-955");
        assertEquals(ForecastOverrideStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        ForecastOverride item = ForecastOverrides.newForecastOverride("code-978", "name-955");
        try {
            item.moveTo(ForecastOverrideStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastOverrideStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ForecastOverride item = ForecastOverrides.newForecastOverride("code-978", "name-955");
        item.setStatus(ForecastOverrideStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastOverrideStatus.PLANNED), "move");
    }
}
