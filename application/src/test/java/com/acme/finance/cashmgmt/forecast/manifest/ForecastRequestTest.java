package com.acme.finance.cashmgmt.forecast.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastRequestTest {
    @Test
    void startsInDraft() {
        ForecastRequest item = ForecastRequests.newForecastRequest("code-179", "name-783");
        assertEquals(ForecastRequestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        ForecastRequest item = ForecastRequests.newForecastRequest("code-179", "name-783");
        try {
            item.moveTo(ForecastRequestStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastRequestStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ForecastRequest item = ForecastRequests.newForecastRequest("code-179", "name-783");
        item.setStatus(ForecastRequestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastRequestStatus.DRAFT), "move");
    }
}
