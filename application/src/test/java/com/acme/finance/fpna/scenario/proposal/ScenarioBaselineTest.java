package com.acme.finance.fpna.scenario.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioBaselineTest {
    @Test
    void startsInIdle() {
        ScenarioBaseline item = ScenarioBaselines.newScenarioBaseline("code-970", "name-362");
        assertEquals(ScenarioBaselineStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ScenarioBaseline item = ScenarioBaselines.newScenarioBaseline("code-970", "name-362");
        try {
            item.moveTo(ScenarioBaselineStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioBaselineStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ScenarioBaseline item = ScenarioBaselines.newScenarioBaseline("code-970", "name-362");
        item.setStatus(ScenarioBaselineStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioBaselineStatus.IDLE), "move");
    }
}
