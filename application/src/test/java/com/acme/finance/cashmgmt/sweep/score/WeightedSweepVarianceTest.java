package com.acme.finance.cashmgmt.sweep.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedSweepVarianceTest {
    @Test
    void startsInRequested() {
        WeightedSweepVariance item = WeightedSweepVariances.newWeightedSweepVariance("code-911", "title-729");
        assertEquals(WeightedSweepVarianceStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        WeightedSweepVariance item = WeightedSweepVariances.newWeightedSweepVariance("code-911", "title-729");
        try {
            item.moveTo(WeightedSweepVarianceStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedSweepVarianceStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        WeightedSweepVariance item = WeightedSweepVariances.newWeightedSweepVariance("code-911", "title-729");
        item.setStatus(WeightedSweepVarianceStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedSweepVarianceStatus.REQUESTED), "move");
    }
}
