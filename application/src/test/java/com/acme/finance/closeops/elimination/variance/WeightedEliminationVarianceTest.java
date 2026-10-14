package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedEliminationVarianceTest {
    @Test
    void startsInNew() {
        WeightedEliminationVariance item = WeightedEliminationVariances.newWeightedEliminationVariance("code-477", "label-462");
        assertEquals(WeightedEliminationVarianceStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        WeightedEliminationVariance item = WeightedEliminationVariances.newWeightedEliminationVariance("code-477", "label-462");
        try {
            item.moveTo(WeightedEliminationVarianceStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedEliminationVarianceStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WeightedEliminationVariance item = WeightedEliminationVariances.newWeightedEliminationVariance("code-477", "label-462");
        item.setStatus(WeightedEliminationVarianceStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedEliminationVarianceStatus.NEW), "move");
    }
}
