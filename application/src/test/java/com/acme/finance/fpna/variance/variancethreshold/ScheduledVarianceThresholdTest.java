package com.acme.finance.fpna.variance.variancethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledVarianceThresholdTest {
    @Test
    void startsInIdle() {
        ScheduledVarianceThreshold item = ScheduledVarianceThresholds.newScheduledVarianceThreshold("code-28", "label-944");
        assertEquals(ScheduledVarianceThresholdStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ScheduledVarianceThreshold item = ScheduledVarianceThresholds.newScheduledVarianceThreshold("code-28", "label-944");
        try {
            item.moveTo(ScheduledVarianceThresholdStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledVarianceThresholdStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ScheduledVarianceThreshold item = ScheduledVarianceThresholds.newScheduledVarianceThreshold("code-28", "label-944");
        item.setStatus(ScheduledVarianceThresholdStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledVarianceThresholdStatus.IDLE), "move");
    }
}
