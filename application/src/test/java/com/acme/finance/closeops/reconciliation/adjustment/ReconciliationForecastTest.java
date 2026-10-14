package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationForecastTest {
    @Test
    void startsInPlanned() {
        ReconciliationForecast item = ReconciliationForecasts.newReconciliationForecast("code-636", "title-477");
        assertEquals(ReconciliationForecastStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ReconciliationForecast item = ReconciliationForecasts.newReconciliationForecast("code-636", "title-477");
        try {
            item.moveTo(ReconciliationForecastStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationForecastStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ReconciliationForecast item = ReconciliationForecasts.newReconciliationForecast("code-636", "title-477");
        item.setStatus(ReconciliationForecastStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationForecastStatus.PLANNED), "move");
    }
}
