package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPerformanceObligationCheckpointTest {
    @Test
    void startsInCreated() {
        StrictPerformanceObligationCheckpoint item = StrictPerformanceObligationCheckpoints.newStrictPerformanceObligationCheckpoint("code-671", "title-146");
        assertEquals(StrictPerformanceObligationCheckpointStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        StrictPerformanceObligationCheckpoint item = StrictPerformanceObligationCheckpoints.newStrictPerformanceObligationCheckpoint("code-671", "title-146");
        try {
            item.moveTo(StrictPerformanceObligationCheckpointStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictPerformanceObligationCheckpointStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StrictPerformanceObligationCheckpoint item = StrictPerformanceObligationCheckpoints.newStrictPerformanceObligationCheckpoint("code-671", "title-146");
        item.setStatus(StrictPerformanceObligationCheckpointStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictPerformanceObligationCheckpointStatus.CREATED), "move");
    }
}
