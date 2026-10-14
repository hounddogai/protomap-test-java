package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledForecastDraftTest {
    @Test
    void startsInIdle() {
        ScheduledForecastDraft item = ScheduledForecastDrafts.newScheduledForecastDraft("code-920", "name-986");
        assertEquals(ScheduledForecastDraftStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ScheduledForecastDraft item = ScheduledForecastDrafts.newScheduledForecastDraft("code-920", "name-986");
        try {
            item.moveTo(ScheduledForecastDraftStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledForecastDraftStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ScheduledForecastDraft item = ScheduledForecastDrafts.newScheduledForecastDraft("code-920", "name-986");
        item.setStatus(ScheduledForecastDraftStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledForecastDraftStatus.IDLE), "move");
    }
}
