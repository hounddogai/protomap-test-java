package com.acme.finance.cashmgmt.forecast.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastRollupTest {
    @Test
    void startsInDraft() {
        ForecastRollup item = ForecastRollups.newForecastRollup("code-987", "label-287");
        assertEquals(ForecastRollupStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        ForecastRollup item = ForecastRollups.newForecastRollup("code-987", "label-287");
        try {
            item.moveTo(ForecastRollupStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastRollupStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ForecastRollup item = ForecastRollups.newForecastRollup("code-987", "label-287");
        item.setStatus(ForecastRollupStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastRollupStatus.DRAFT), "move");
    }
}
