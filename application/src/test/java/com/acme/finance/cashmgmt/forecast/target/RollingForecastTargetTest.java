package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingForecastTargetTest {
    @Test
    void startsInProposed() {
        RollingForecastTarget item = RollingForecastTargets.newRollingForecastTarget("code-553", "label-177");
        assertEquals(RollingForecastTargetStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        RollingForecastTarget item = RollingForecastTargets.newRollingForecastTarget("code-553", "label-177");
        try {
            item.moveTo(RollingForecastTargetStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingForecastTargetStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RollingForecastTarget item = RollingForecastTargets.newRollingForecastTarget("code-553", "label-177");
        item.setStatus(RollingForecastTargetStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingForecastTargetStatus.PROPOSED), "move");
    }
}
