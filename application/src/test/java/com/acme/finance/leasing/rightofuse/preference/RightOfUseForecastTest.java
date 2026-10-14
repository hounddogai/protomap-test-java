package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseForecastTest {
    @Test
    void startsInPlanned() {
        RightOfUseForecast item = RightOfUseForecasts.newRightOfUseForecast("code-908", "name-354");
        assertEquals(RightOfUseForecastStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        RightOfUseForecast item = RightOfUseForecasts.newRightOfUseForecast("code-908", "name-354");
        try {
            item.moveTo(RightOfUseForecastStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseForecastStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RightOfUseForecast item = RightOfUseForecasts.newRightOfUseForecast("code-908", "name-354");
        item.setStatus(RightOfUseForecastStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseForecastStatus.PLANNED), "move");
    }
}
