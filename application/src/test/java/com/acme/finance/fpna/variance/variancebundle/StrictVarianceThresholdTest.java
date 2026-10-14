package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictVarianceThresholdTest {
    @Test
    void startsInNew() {
        StrictVarianceThreshold item = StrictVarianceThresholds.newStrictVarianceThreshold("code-485", "name-974");
        assertEquals(StrictVarianceThresholdStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        StrictVarianceThreshold item = StrictVarianceThresholds.newStrictVarianceThreshold("code-485", "name-974");
        try {
            item.moveTo(StrictVarianceThresholdStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictVarianceThresholdStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        StrictVarianceThreshold item = StrictVarianceThresholds.newStrictVarianceThreshold("code-485", "name-974");
        item.setStatus(StrictVarianceThresholdStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictVarianceThresholdStatus.NEW), "move");
    }
}
