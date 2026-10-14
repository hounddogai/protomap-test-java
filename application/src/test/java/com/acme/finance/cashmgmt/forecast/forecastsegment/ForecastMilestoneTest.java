package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastMilestoneTest {
    @Test
    void startsInProposed() {
        ForecastMilestone item = ForecastMilestones.newForecastMilestone("code-544", "title-370");
        assertEquals(ForecastMilestoneStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        ForecastMilestone item = ForecastMilestones.newForecastMilestone("code-544", "title-370");
        try {
            item.moveTo(ForecastMilestoneStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastMilestoneStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ForecastMilestone item = ForecastMilestones.newForecastMilestone("code-544", "title-370");
        item.setStatus(ForecastMilestoneStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastMilestoneStatus.PROPOSED), "move");
    }
}
