package com.acme.finance.fpna.scenario.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioSegmentTest {
    @Test
    void startsInNew() {
        ScenarioSegment item = ScenarioSegments.newScenarioSegment("code-548", "label-366");
        assertEquals(ScenarioSegmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        ScenarioSegment item = ScenarioSegments.newScenarioSegment("code-548", "label-366");
        try {
            item.moveTo(ScenarioSegmentStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioSegmentStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ScenarioSegment item = ScenarioSegments.newScenarioSegment("code-548", "label-366");
        item.setStatus(ScenarioSegmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioSegmentStatus.NEW), "move");
    }
}
