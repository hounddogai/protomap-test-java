package com.acme.finance.investor.allocation.allocationitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingAllocationForecastTest {
    @Test
    void startsInOpen() {
        PendingAllocationForecast item = PendingAllocationForecasts.newPendingAllocationForecast("code-240", "label-922");
        assertEquals(PendingAllocationForecastStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        PendingAllocationForecast item = PendingAllocationForecasts.newPendingAllocationForecast("code-240", "label-922");
        try {
            item.moveTo(PendingAllocationForecastStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingAllocationForecastStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PendingAllocationForecast item = PendingAllocationForecasts.newPendingAllocationForecast("code-240", "label-922");
        item.setStatus(PendingAllocationForecastStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingAllocationForecastStatus.OPEN), "move");
    }
}
