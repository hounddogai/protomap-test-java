package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictForecastDraftTest {
    @Test
    void startsInIdle() {
        StrictForecastDraft item = StrictForecastDrafts.newStrictForecastDraft("code-378", "name-855");
        assertEquals(StrictForecastDraftStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        StrictForecastDraft item = StrictForecastDrafts.newStrictForecastDraft("code-378", "name-855");
        try {
            item.moveTo(StrictForecastDraftStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictForecastDraftStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        StrictForecastDraft item = StrictForecastDrafts.newStrictForecastDraft("code-378", "name-855");
        item.setStatus(StrictForecastDraftStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictForecastDraftStatus.IDLE), "move");
    }
}
