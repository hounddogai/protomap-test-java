package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingForecastCycleTest {
    @Test
    void startsInDraft() {
        RollingForecastCycle item = RollingForecastCycles.newRollingForecastCycle("code-308", "title-935");
        assertEquals(RollingForecastCycleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        RollingForecastCycle item = RollingForecastCycles.newRollingForecastCycle("code-308", "title-935");
        try {
            item.moveTo(RollingForecastCycleStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingForecastCycleStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RollingForecastCycle item = RollingForecastCycles.newRollingForecastCycle("code-308", "title-935");
        item.setStatus(RollingForecastCycleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingForecastCycleStatus.DRAFT), "move");
    }
}
