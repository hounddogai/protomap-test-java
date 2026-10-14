package com.acme.finance.fpna.variance.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceEstimateTest {
    @Test
    void startsInIdle() {
        VarianceEstimate item = VarianceEstimates.newVarianceEstimate("code-298", "title-482");
        assertEquals(VarianceEstimateStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        VarianceEstimate item = VarianceEstimates.newVarianceEstimate("code-298", "title-482");
        try {
            item.moveTo(VarianceEstimateStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceEstimateStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        VarianceEstimate item = VarianceEstimates.newVarianceEstimate("code-298", "title-482");
        item.setStatus(VarianceEstimateStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceEstimateStatus.IDLE), "move");
    }
}
