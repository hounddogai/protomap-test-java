package com.acme.finance.cashmgmt.forecast.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastGroupTest {
    @Test
    void startsInDraft() {
        ForecastGroup item = ForecastGroups.newForecastGroup("code-796", "label-925");
        assertEquals(ForecastGroupStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        ForecastGroup item = ForecastGroups.newForecastGroup("code-796", "label-925");
        try {
            item.moveTo(ForecastGroupStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastGroupStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ForecastGroup item = ForecastGroups.newForecastGroup("code-796", "label-925");
        item.setStatus(ForecastGroupStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastGroupStatus.DRAFT), "move");
    }
}
