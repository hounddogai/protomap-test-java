package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalPoolThresholdTest {
    @Test
    void startsInPlanned() {
        SeasonalPoolThreshold item = SeasonalPoolThresholds.newSeasonalPoolThreshold("code-119", "name-495");
        assertEquals(SeasonalPoolThresholdStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        SeasonalPoolThreshold item = SeasonalPoolThresholds.newSeasonalPoolThreshold("code-119", "name-495");
        try {
            item.moveTo(SeasonalPoolThresholdStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalPoolThresholdStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SeasonalPoolThreshold item = SeasonalPoolThresholds.newSeasonalPoolThreshold("code-119", "name-495");
        item.setStatus(SeasonalPoolThresholdStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalPoolThresholdStatus.PLANNED), "move");
    }
}
