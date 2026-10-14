package com.acme.finance.fpna.variance.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryVarianceThresholdTest {
    @Test
    void startsInIdle() {
        PrimaryVarianceThreshold item = PrimaryVarianceThresholds.newPrimaryVarianceThreshold("code-939", "name-980");
        assertEquals(PrimaryVarianceThresholdStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        PrimaryVarianceThreshold item = PrimaryVarianceThresholds.newPrimaryVarianceThreshold("code-939", "name-980");
        try {
            item.moveTo(PrimaryVarianceThresholdStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryVarianceThresholdStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PrimaryVarianceThreshold item = PrimaryVarianceThresholds.newPrimaryVarianceThreshold("code-939", "name-980");
        item.setStatus(PrimaryVarianceThresholdStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryVarianceThresholdStatus.IDLE), "move");
    }
}
