package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedNavThresholdTest {
    @Test
    void startsInOpen() {
        WeightedNavThreshold item = WeightedNavThresholds.newWeightedNavThreshold("code-732", "label-898");
        assertEquals(WeightedNavThresholdStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        WeightedNavThreshold item = WeightedNavThresholds.newWeightedNavThreshold("code-732", "label-898");
        try {
            item.moveTo(WeightedNavThresholdStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedNavThresholdStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        WeightedNavThreshold item = WeightedNavThresholds.newWeightedNavThreshold("code-732", "label-898");
        item.setStatus(WeightedNavThresholdStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedNavThresholdStatus.OPEN), "move");
    }
}
