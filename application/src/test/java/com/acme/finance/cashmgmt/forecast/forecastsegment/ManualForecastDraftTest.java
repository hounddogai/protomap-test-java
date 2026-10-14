package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualForecastDraftTest {
    @Test
    void startsInProposed() {
        ManualForecastDraft item = ManualForecastDrafts.newManualForecastDraft("code-280", "name-247");
        assertEquals(ManualForecastDraftStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ManualForecastDraft item = ManualForecastDrafts.newManualForecastDraft("code-280", "name-247");
        try {
            item.moveTo(ManualForecastDraftStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualForecastDraftStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ManualForecastDraft item = ManualForecastDrafts.newManualForecastDraft("code-280", "name-247");
        item.setStatus(ManualForecastDraftStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualForecastDraftStatus.PROPOSED), "move");
    }
}
