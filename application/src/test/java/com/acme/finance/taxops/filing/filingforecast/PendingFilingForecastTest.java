package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingFilingForecastTest {
    @Test
    void startsInPlanned() {
        PendingFilingForecast item = PendingFilingForecasts.newPendingFilingForecast("code-653", "name-277");
        assertEquals(PendingFilingForecastStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        PendingFilingForecast item = PendingFilingForecasts.newPendingFilingForecast("code-653", "name-277");
        try {
            item.moveTo(PendingFilingForecastStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingFilingForecastStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PendingFilingForecast item = PendingFilingForecasts.newPendingFilingForecast("code-653", "name-277");
        item.setStatus(PendingFilingForecastStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingFilingForecastStatus.PLANNED), "move");
    }
}
