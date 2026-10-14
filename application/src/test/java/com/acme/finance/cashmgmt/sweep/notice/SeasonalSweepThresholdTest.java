package com.acme.finance.cashmgmt.sweep.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalSweepThresholdTest {
    @Test
    void startsInIdle() {
        SeasonalSweepThreshold item = SeasonalSweepThresholds.newSeasonalSweepThreshold("code-437", "title-849");
        assertEquals(SeasonalSweepThresholdStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        SeasonalSweepThreshold item = SeasonalSweepThresholds.newSeasonalSweepThreshold("code-437", "title-849");
        try {
            item.moveTo(SeasonalSweepThresholdStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalSweepThresholdStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SeasonalSweepThreshold item = SeasonalSweepThresholds.newSeasonalSweepThreshold("code-437", "title-849");
        item.setStatus(SeasonalSweepThresholdStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalSweepThresholdStatus.IDLE), "move");
    }
}
