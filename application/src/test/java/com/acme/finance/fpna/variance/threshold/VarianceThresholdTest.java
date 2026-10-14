package com.acme.finance.fpna.variance.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceThresholdTest {
    @Test
    void startsInProposed() {
        VarianceThreshold item = VarianceThresholds.newVarianceThreshold("code-627", "name-58");
        assertEquals(VarianceThresholdStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        VarianceThreshold item = VarianceThresholds.newVarianceThreshold("code-627", "name-58");
        try {
            item.moveTo(VarianceThresholdStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceThresholdStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        VarianceThreshold item = VarianceThresholds.newVarianceThreshold("code-627", "name-58");
        item.setStatus(VarianceThresholdStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceThresholdStatus.PROPOSED), "move");
    }
}
