package com.acme.finance.cashmgmt.forecast.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalForecastMilestoneTest {
    @Test
    void startsInNew() {
        RegionalForecastMilestone item = RegionalForecastMilestones.newRegionalForecastMilestone("code-821", "label-213");
        assertEquals(RegionalForecastMilestoneStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        RegionalForecastMilestone item = RegionalForecastMilestones.newRegionalForecastMilestone("code-821", "label-213");
        try {
            item.moveTo(RegionalForecastMilestoneStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalForecastMilestoneStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RegionalForecastMilestone item = RegionalForecastMilestones.newRegionalForecastMilestone("code-821", "label-213");
        item.setStatus(RegionalForecastMilestoneStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalForecastMilestoneStatus.NEW), "move");
    }
}
