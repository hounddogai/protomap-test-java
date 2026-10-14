package com.acme.finance.fpna.scenario.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioThresholdTest {
    @Test
    void startsInNew() {
        ScenarioThreshold item = ScenarioThresholds.newScenarioThreshold("code-369", "name-26");
        assertEquals(ScenarioThresholdStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        ScenarioThreshold item = ScenarioThresholds.newScenarioThreshold("code-369", "name-26");
        try {
            item.moveTo(ScenarioThresholdStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioThresholdStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ScenarioThreshold item = ScenarioThresholds.newScenarioThreshold("code-369", "name-26");
        item.setStatus(ScenarioThresholdStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioThresholdStatus.NEW), "move");
    }
}
