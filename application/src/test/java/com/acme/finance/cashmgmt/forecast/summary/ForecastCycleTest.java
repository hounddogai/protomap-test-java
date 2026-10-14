package com.acme.finance.cashmgmt.forecast.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastCycleTest {
    @Test
    void startsInProposed() {
        ForecastCycle item = ForecastCycles.newForecastCycle("code-450", "name-551");
        assertEquals(ForecastCycleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ForecastCycle item = ForecastCycles.newForecastCycle("code-450", "name-551");
        try {
            item.moveTo(ForecastCycleStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastCycleStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ForecastCycle item = ForecastCycles.newForecastCycle("code-450", "name-551");
        item.setStatus(ForecastCycleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastCycleStatus.PROPOSED), "move");
    }
}
