package com.acme.finance.closeops.periodclose.closeestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPeriodCloseEstimateTest {
    @Test
    void startsInRequested() {
        WeightedPeriodCloseEstimate item = WeightedPeriodCloseEstimates.newWeightedPeriodCloseEstimate("code-818", "title-804");
        assertEquals(WeightedPeriodCloseEstimateStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        WeightedPeriodCloseEstimate item = WeightedPeriodCloseEstimates.newWeightedPeriodCloseEstimate("code-818", "title-804");
        try {
            item.moveTo(WeightedPeriodCloseEstimateStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedPeriodCloseEstimateStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        WeightedPeriodCloseEstimate item = WeightedPeriodCloseEstimates.newWeightedPeriodCloseEstimate("code-818", "title-804");
        item.setStatus(WeightedPeriodCloseEstimateStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedPeriodCloseEstimateStatus.REQUESTED), "move");
    }
}
