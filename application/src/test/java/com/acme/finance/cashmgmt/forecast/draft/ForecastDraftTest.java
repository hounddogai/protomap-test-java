package com.acme.finance.cashmgmt.forecast.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastDraftTest {
    @Test
    void startsInDraft() {
        ForecastDraft item = ForecastDrafts.newForecastDraft("code-338", "label-498");
        assertEquals(ForecastDraftStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        ForecastDraft item = ForecastDrafts.newForecastDraft("code-338", "label-498");
        try {
            item.moveTo(ForecastDraftStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastDraftStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ForecastDraft item = ForecastDrafts.newForecastDraft("code-338", "label-498");
        item.setStatus(ForecastDraftStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastDraftStatus.DRAFT), "move");
    }
}
