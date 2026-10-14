package com.acme.finance.fpna.scenario.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedScenarioOverrideTest {
    @Test
    void startsInRequested() {
        BatchedScenarioOverride item = BatchedScenarioOverrides.newBatchedScenarioOverride("code-23", "name-445");
        assertEquals(BatchedScenarioOverrideStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        BatchedScenarioOverride item = BatchedScenarioOverrides.newBatchedScenarioOverride("code-23", "name-445");
        try {
            item.moveTo(BatchedScenarioOverrideStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedScenarioOverrideStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BatchedScenarioOverride item = BatchedScenarioOverrides.newBatchedScenarioOverride("code-23", "name-445");
        item.setStatus(BatchedScenarioOverrideStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedScenarioOverrideStatus.REQUESTED), "move");
    }
}
